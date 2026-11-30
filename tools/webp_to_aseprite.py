import os
import subprocess
import sys

def webp_to_aseprite(webp_path, output_aseprite_path):
    if not os.path.exists(webp_path):
        print(f"❌ Error: No se encontró el archivo '{webp_path}'")
        return
    
    print(f"🔄 Convirtiendo '{webp_path}' a formato .aseprite...")
    
    # Comando de Aseprite CLI
    # -b : Modo batch (procesa sin abrir la ventana del programa)
    command = [
        "aseprite", 
        "-b", 
        webp_path, 
        "--save-as", 
        output_aseprite_path
    ]
    
    try:
        # Ejecutamos el comando
        subprocess.run(command, check=True, capture_output=True, text=True)
        print(f"✅ ¡Éxito! Archivo generado: {output_aseprite_path}")
    except FileNotFoundError:
        print("❌ Error: No se encontró el comando 'aseprite'.")
        print("💡 Solución: Asegúrate de que Aseprite esté instalado y agregado a las Variables de Entorno (PATH) de tu sistema.")
        print("   En Windows, la ruta suele ser: C:\\Program Files\\Aseprite\\aseprite.exe")
    except subprocess.CalledProcessError as e:
        print(f"❌ Error al ejecutar Aseprite CLI:")
        print(e.stderr)

# ==========================================
# EJEMPLO DE USO
# ==========================================
if __name__ == "__main__":
    # 1. Coloca tu archivo webp en la misma carpeta que este script
    input_file = "pokemon_animado.webp"
    
    # 2. Define el nombre de salida (debe terminar en .aseprite)
    output_file = "pokemon_animado.aseprite"
    
    webp_to_aseprite(input_file, output_file)