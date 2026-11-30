import os
import subprocess
import tempfile
import zipfile
import shutil
import re

def natural_sort_key(s):
    """Ordena strings con números de forma natural (frame2 antes que frame10)"""
    return [int(text) if text.isdigit() else text.lower()
            for text in re.split(r'(\d+)', s)]

def zip_to_aseprite(zip_path, output_aseprite_path):
    if not os.path.exists(zip_path):
        print(f"❌ Error: No se encontró el archivo '{zip_path}'")
        return
    
    print(f"📦 Extrayendo '{zip_path}'...")
    
    # 1. Crear carpeta temporal para los PNGs extraídos
    temp_dir = tempfile.mkdtemp(prefix="aseprite_frames_")
    
    try:
        # 2. Extraer solo los PNGs del ZIP
        with zipfile.ZipFile(zip_path, 'r') as zf:
            png_files = [f for f in zf.namelist() if f.lower().endswith('.png')]
            
            if not png_files:
                print("❌ Error: No se encontraron archivos PNG en el ZIP.")
                return
            
            print(f"   Encontrados {len(png_files)} PNGs")
            
            # Extraer cada PNG a la carpeta temporal
            for png in png_files:
                # Extraer solo el nombre del archivo (sin subdirectorios)
                filename = os.path.basename(png)
                if not filename:
                    continue
                    
                with zf.open(png) as source, open(os.path.join(temp_dir, filename), 'wb') as target:
                    shutil.copyfileobj(source, target)
        
        # 3. Ordenar los PNGs de forma natural (frame2 antes que frame10)
        extracted_pngs = sorted(
            [f for f in os.listdir(temp_dir) if f.lower().endswith('.png')],
            key=natural_sort_key
        )
        
        print(f"   Frames ordenados: {extracted_pngs[:3]}... {extracted_pngs[-3:]}")
        
        # 4. Construir el comando de Aseprite CLI
        full_paths = [os.path.join(temp_dir, f) for f in extracted_pngs]
        
        command = ["aseprite", "-b"] + full_paths + ["--save-as", output_aseprite_path]
        
        print(f"🔄 Generando '{output_aseprite_path}' con {len(extracted_pngs)} frames...")
        
        # 5. Ejecutar Aseprite
        subprocess.run(command, check=True, capture_output=True, text=True)
        print(f"✅ ¡Éxito! Archivo generado: {output_aseprite_path}")
        
    except FileNotFoundError:
        print("❌ Error: No se encontró el comando 'aseprite'.")
        print("💡 Asegúrate de que Aseprite esté en tu PATH.")
    except subprocess.CalledProcessError as e:
        print(f"❌ Error al ejecutar Aseprite CLI:")
        print(e.stderr)
    finally:
        # 6. Limpiar la carpeta temporal SIEMPRE
        shutil.rmtree(temp_dir, ignore_errors=True)
        print("🧹 Carpeta temporal limpiada.")

# ==========================================
# EJEMPLO DE USO
# ==========================================
if __name__ == "__main__":
    zip_to_aseprite("pokemon_sprites.zip", "pokemon_animado.aseprite")