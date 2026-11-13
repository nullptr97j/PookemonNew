#!/usr/bin/env bash

RECURSOS=core/src/main/java/io/github/utp/recursos

.venv/bin/python tools/pack.py sprites $RECURSOS
python3 tools/tilemap_build.py $RECURSOS