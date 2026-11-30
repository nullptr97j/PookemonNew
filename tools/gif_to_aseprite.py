import os
import subprocess

def gif_to_aseprite(gif_path, output_aseprite_path):
    if not os.path.exists(gif_path):
        print(f"❌ Error: No se encontró el archivo '{gif_path}'")
        return
    
    print(f"🔄 Convirtiendo '{gif_path}' a formato .aseprite...")
    
    # Comando de Aseprite CLI
    # -b : Modo batch (procesa sin abrir la ventana del programa)
    command = [
        "aseprite", 
        "-b", 
        gif_path, 
        "--save-as", 
        output_aseprite_path
    ]
    
    try:
        subprocess.run(command, check=True, capture_output=True, text=True)
        print(f"✅ ¡Éxito! Archivo generado: {output_aseprite_path}")
    except FileNotFoundError:
        print("❌ Error: No se encontró el comando 'aseprite'.")
        print("💡 Asegúrate de que Aseprite esté en tu PATH.")
    except subprocess.CalledProcessError as e:
        print(f"❌ Error al ejecutar Aseprite CLI:")
        print(e.stderr)

if __name__ == "__main__":
    gif_to_aseprite("pokemon_animado.gif", "pokemon_animado.aseprite")