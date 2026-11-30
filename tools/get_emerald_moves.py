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
    """Fetch type and power for a move."""
    try:
        data = fetch_json(f"{BASE_URL}/move/{move_name}")
        return {
            "type": data["type"]["name"],
            "power": data["power"] if data["power"] is not None else "—",
        }
    except Exception:
        return {"type": "?", "power": "?"}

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

def get_cry(pokemon_data):
    cries = pokemon_data.get("cries") or {}
    latest = cries.get("latest") or cries.get("legacy")
    if not latest:
        return None
    try:
        return latest.rstrip("/").split("/")[-1].split(".")[0]
    except IndexError:
        return None

def get_sprites(pokemon_data):
    """Extract sprite URLs from the /pokemon response."""
    s = pokemon_data.get("sprites", {})
    other = s.get("other", {})
    artwork = other.get("official-artwork", {})
    return {
        "front_default": s.get("front_default"),
        "official_artwork": artwork.get("front_default"),
    }

def describe(pokemon):
    print(f"\n{'=' * 50}")
    print(f"  {pokemon.capitalize()}")
    print(f"{'=' * 50}")

    learnset, raw_data = get_emerald_learnset(pokemon)
    cry_id = get_cry(raw_data)
    sprites = get_sprites(raw_data)

    print(f"Cry ID: {cry_id if cry_id is not None else 'n/a'}")
    print(f"Sprite (front):   {sprites['front_default'] or 'n/a'}")
    print(f"Sprite (artwork): {sprites['official_artwork'] or 'n/a'}")

    level, moves, stopped = simulate_until_four_moves(learnset, pokemon)
    status = "reached 4 moves" if stopped else "ran out of moves"
    print(f"\nStopped at level {level} ({status})")

    print(f"\nMoveset:")
    print(f"  {'Move':<20}{'Type':<12}{'Power':>6}")
    print(f"  {'-' * 38}")
    for move in moves:
        details = get_move_details(move)
        print(f"  {move:<20}{details['type']:<12}{str(details['power']):>6}")

    base, computed = get_stats(pokemon, level)
    print(f"\nStats at level {level} (simplified):")
    print(f"  {'Stat':<15}{'Base':>6}{'Computed':>12}")
    print(f"  {'-' * 33}")
    for stat in ["hp", "attack", "defense", "special-attack", "special-defense", "speed"]:
        if stat in base:
            print(f"  {stat:<15}{base[stat]:>6}{computed[stat]:>12}")

if __name__ == "__main__":
    for mon in ["pikachu", "bulbasaur", "charmander"]:
        describe(mon)