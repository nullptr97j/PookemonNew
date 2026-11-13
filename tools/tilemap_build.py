import xml.etree.ElementTree as ET
import sys
import types
import ast

from pathlib import Path

dst = Path(sys.argv[1])

tileset_name = "Estadio"

tree = ET.parse("tilesets/" + tileset_name.lower() + ".tmx")
root = tree.getroot()

map_width = int(root.attrib.get("width"))
map_height = int(root.attrib.get("height"))

layers = []
for i in range(1, len(root)):
    tiled_layer = root[i]
    layer = types.SimpleNamespace()
    layer.name = tiled_layer.get("name")

    if layer.name != "colisiones":
        continue

    csv_layer_tiles = tiled_layer[0].text

    layer.data = [int(t) for t in csv_layer_tiles.replace(",", " ").split()]
    layers.append(layer)

output = f"""package io.github.utp.recursos;
import io.github.utp.juego.Capa;

public final class {tileset_name}Mapa {{
"""

output += f"    public static final int ANCHO = {map_width};\n"
output += f"    public static final int ALTO = {map_height};\n"

for layer in layers:
    layer_name = layer.name.upper()
    output += f"    public static final Capa CAPA_{layer_name} = new Capa (new int[] {{\n"

    i = 0
    for y in range(map_height):
        output += "        "
        for x in range(map_width-1):
            output += f"{layer.data[i]}, "
            i += 1

        output += f"{layer.data[i]},\n"
        i += 1
        
    output += "    }, ANCHO, ALTO);\n\n"
output += "}"

(dst / f"{tileset_name}Mapa.java").write_text(output)