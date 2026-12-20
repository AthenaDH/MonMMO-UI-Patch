"""Index the freshly built 0.2.222 patch for the 0.2.225 remapper."""

import pickle
from pathlib import Path
from zipfile import ZipFile

from cls import parse

tools = Path(__file__).resolve().parent
source = tools.parents[1] / "dist" / "MonMMO-DarkGlass-Patch.jar"
classes = {}
with ZipFile(source) as jar:
    for name in jar.namelist():
        if name.endswith(".class"):
            parsed = parse(jar.read(name))
            classes[parsed["name"]] = parsed
with (tools / "P.pkl").open("wb") as handle:
    pickle.dump(classes, handle)
print(f"Indexed {len(classes)} patch classes")
