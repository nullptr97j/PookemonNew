import json
import os
import time
import requests

BASE_URL = "https://pokeapi.co/api/v2"
VERSION_GROUP = "emerald"
MAX_LEVEL = 100
TARGET_MOVES = 4
CACHE_DIR = os.path.expanduser("~/.cache/poke-emerald")
CACHE_TTL = 86400  # 24 hours

os.makedirs(CACHE_DIR, exist_ok=True)
_cache = {}

def _cache_path(url):
    safe = url.replace(BASE_URL, "").strip("/").replace("/", "_")
    return os.path.join(CACHE_DIR, safe + ".json")

def fetch_json(url):
    """Fetch with in-memory + disk cache. Disk cache respects TTL."""
    if url in _cache:
        return _cache[url]

    path = _cache_path(url)
    if os.path.exists(path):
        age = time.time() - os.path.getmtime(path)
        if age < CACHE_TTL:
            with open(path) as f:
                data = json.load(f)
            _cache[url] = data
            return data

    resp = requests.get(url, timeout=10)
    resp.raise_for_status()
    data = resp.json()
    with open(path, "w") as f:
        json.dump(data, f)
    _cache[url] = data
    return data

def get_emerald_learnset(pokemon_name):
    data = fetch_json(f"{BASE_URL}/pokemon/{pokemon_name}")
    learnset = {}
    for move_entry in data["moves"]:
        move_name = move_entry["move"]["name"]
        for detail in move_entry["version_group_details"]:
            if (detail["version_group"]["name"] == VERSION_GROUP
                    and detail["move_learn_method"]["name"] == "level-up"):
                lvl = detail["level_learned_at"]
                if move_name not in learnset or lvl < learnset[move_name]:
                    learnset[move_name] = lvl
    return sorted(((lvl, name) for name, lvl in learnset.items()), key=lambda x: x[0]), data

def get_move_details(move_name):
    """Fetch type, power, accuracy, and PP for a move."""
    try:
        data = fetch_json(f"{BASE_URL}/move/{move_name}")
        power = data["power"]
        accuracy = data["accuracy"]
        
        # En Pokémon, accuracy null significa que el movimiento nunca falla (ej. Swift, Danza Espada)
        # Lo mapeamos a 100 para que la lógica de Java funcione correctamente.
        if accuracy is None:
            accuracy = 100
            
        return {
            "type": data["type"]["name"],
            "power": power if power is not None else 0, # 0 para movimientos de estado
            "accuracy": accuracy,
            "pp": data["pp"]
        }
    except Exception as e:
        print(f"  [warn] No se pudo obtener datos para {move_name}: {e}")
        return {"type": "normal", "power": 0, "accuracy": 100, "pp": 10}

def simulate_until_four_moves(learnset, pokemon_name, target_moves=TARGET_MOVES):
    moves_known = []
    level = 1
    learn_queue = list(learnset)

    if not learn_queue:
        return level, moves_known, False

    while level <= MAX_LEVEL:
        learned_this_level = []
        while learn_queue and learn_queue[0][0] == level:
            _, move = learn_queue.pop(0)
            if move not in moves_known:
                moves_known.append(move)
                learned_this_level.append(move)

        if learned_this_level:
            print(f"  [log] level {level}: learned {', '.join(learned_this_level)} "
                  f"-> now knows {len(moves_known)} move(s)")

        if len(moves_known) >= target_moves:
            return level, moves_known, True

        if not learn_queue:
            return level, moves_known, False

        level += 1

    return level, moves_known, False

def get_stats(pokemon_name, level):
    data = fetch_json(f"{BASE_URL}/pokemon/{pokemon_name}")
    base = {s["stat"]["name"]: s["base_stat"] for s in data["stats"]}
    computed = {}
    for stat, b in base.items():
        if stat == "hp":
            computed[stat] = (2 * b + 100) * level // 100 + 10
        else:
            computed[stat] = (2 * b) * level // 100 + 5
    return base, computed

def describe(pokemon):
    print(f"\n{'=' * 60}")
    print(f"  {pokemon.capitalize()}")
    print(f"{'=' * 60}")

    learnset, raw_data = get_emerald_learnset(pokemon)
    level, moves, stopped = simulate_until_four_moves(learnset, pokemon)
    status = "reached 4 moves" if stopped else "ran out of moves"
    print(f"\nStopped at level {level} ({status})")

    print(f"\nMoveset:")
    print(f"  {'Move':<15}{'Type':<10}{'Power':>5}{'Acc':>5}{'PP':>4}")
    print(f"  {'-' * 45}")
    
    move_data_list = []
    for move in moves:
        details = get_move_details(move)
        move_data_list.append((move, details))
        acc_str = "—" if details['accuracy'] == 100 else str(details['accuracy'])
        print(f"  {move:<15}{details['type']:<10}{str(details['power']):>5}{acc_str:>5}{details['pp']:>4}")

    # --- GENERADOR DE CÓDIGO JAVA AUTOMÁTICO ---
    print(f"\n  // --- Copia y pega esto en {pokemon.capitalize()}.java ---")
    print(f"  .conNombre(\"{pokemon.capitalize()}\")")
    
    base, computed = get_stats(pokemon, level)
    print(f"  .conHp({computed['hp']})")
    print(f"  .conNivel({level})")
    print(f"  .conAtaque({computed['attack']})")
    print(f"  .conDefensa({computed['defense']})")
    print(f"  .conAtaqueEspecial({computed['special-attack']})")
    print(f"  .conDefensaEspecial({computed['special-defense']})")
    print(f"  .conVelocidad({computed['speed']})")
    print("  .conMovimientos(")
    
    for i, (move, details) in enumerate(move_data_list):
        comma = "," if i < len(move_data_list) - 1 else ""
        # Formateamos el nombre del movimiento para que se vea bien en Java (ej. thunder-shock -> Thunder Shock)
        formatted_name = move.replace("-", " ").title()
        print(f"      new Movimiento(\"{formatted_name}\", {details['power']}, {details['accuracy']}, {details['pp']}){comma}")
    
    print("  )")

if __name__ == "__main__":
    for mon in ["pikachu", "bulbasaur", "charmander"]:
        describe(mon)