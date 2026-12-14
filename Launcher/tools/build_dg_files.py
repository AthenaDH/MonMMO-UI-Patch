import sys,os,struct,pefile
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
from assets import table
# Like build_dg.py, but the three Dark Glass files come from a folder (index.html, styles.css,
# js/src-tauri/ui/main.js) instead of an older Dark Glass exe.
# usage: build_dg_files.py <official.exe> <folder> <out.exe>
import brotli
src,folder,out=sys.argv[1:4]
pe=pefile.PE(src); base=pe.OPTIONAL_HEADER.ImageBase
sec=pe.OPTIONAL_HEADER.DATA_DIRECTORY[pefile.DIRECTORY_ENTRY['IMAGE_DIRECTORY_ENTRY_SECURITY']]
print('signature dir',hex(sec.VirtualAddress),sec.Size)
tof,dof,offof=table(src)
want=('/index.html','/styles.css','/js/src-tauri/ui/main.js')
blobs={k:brotli.compress(open(os.path.join(folder,*k.strip('/').split('/')),'rb').read(),quality=11) for k in want}
data=bytearray(open(src,'rb').read())
# The backend adds a content policy header whose connect-src is only the IPC origins. Widen it, same
# length, to every *.localhost port so the Mods page can reach the Dark Glass Updater on dg.localhost.
old,new=b'ipc: http://ipc.localhost',b'ipc: http://*.localhost:*'
assert len(old)==len(new) and data.count(old)==1, 'policy string not found once'
data=data.replace(old,new)
FA=pe.OPTIONAL_HEADER.FileAlignment; SA=pe.OPTIONAL_HEADER.SectionAlignment
last=pe.sections[-1]
al=lambda x,a:(x+a-1)//a*a
newva=al(last.VirtualAddress+last.Misc_VirtualSize,SA)
rawend=al(last.PointerToRawData+last.SizeOfRawData,FA)
if sec.VirtualAddress: # drop signature (it would no longer be valid)
    assert sec.VirtualAddress>=rawend; del data[sec.VirtualAddress:]; 
    struct.pack_into('<II',data,sec.get_file_offset(),0,0)
del data[rawend:]
payload=bytearray(); ptrs={}
for k in want:
    ptrs[k]=(base+newva+len(payload),len(blobs[k])); payload+=blobs[k]
    payload+=b'\0'*(al(len(payload),16)-len(payload))
vsize=len(payload); rsize=al(vsize,FA); payload+=b'\0'*(rsize-vsize)
# section header
hoff=pe.sections[-1].get_file_offset()+40
assert hoff+40<=pe.sections[0].PointerToRawData, 'no header room'
assert data[hoff:hoff+40]==b'\0'*40
struct.pack_into('<8sIIIIIIHHI',data,hoff,b'.dgui',vsize,newva,rsize,rawend,0,0,0,0,0x40000040)
nsoff=pe.FILE_HEADER.get_file_offset()+2
struct.pack_into('<H',data,nsoff,pe.FILE_HEADER.NumberOfSections+1)
struct.pack_into('<I',data,pe.OPTIONAL_HEADER.get_file_offset()+56,al(newva+vsize,SA))  # SizeOfImage
for o,k,b,bl,bn in tof:
    if k in want: struct.pack_into('<QQ',data,o+16,*ptrs[k]); print('repointed',k,ptrs[k][1])
data+=payload
open(out,'wb').write(data)
p2=pefile.PE(out); p2.OPTIONAL_HEADER.CheckSum=p2.generate_checksum(); p2.write(out); print('written',len(data))
