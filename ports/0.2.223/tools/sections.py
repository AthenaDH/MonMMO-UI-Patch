import pefile,sys
for f in sys.argv[1:]:
    pe=pefile.PE(f,fast_load=True); print(f.split('/')[-1], hex(pe.OPTIONAL_HEADER.ImageBase))
    for s in pe.sections: print('  ',s.Name.rstrip(b'\0'),hex(s.VirtualAddress),hex(s.Misc_VirtualSize),hex(s.PointerToRawData),hex(s.SizeOfRawData))
