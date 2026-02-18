# 📱 Guía Rápida - Crear Emulador Android

## Método 1: Desde Android Studio (RECOMENDADO)

### Pasos:
1. Abre **Android Studio**
2. Click en **Tools** → **Device Manager** (o icono de teléfono en la barra)
3. Click en **Create Device** (botón +)
4. Selecciona **Phone** → **Pixel 5** → **Next**
5. En System Image, selecciona **UpsideDownCake (API 34)**
   - Si no está descargado, click en **Download** y espera
6. Click **Next**
7. Deja el nombre por defecto: `Pixel_5_API_34`
8. Click **Finish**

### Iniciar el emulador:
- En Device Manager, click en el botón ▶ (Play) al lado del emulador
- Espera ~30 segundos a que arranque

## Método 2: Desde Línea de Comandos

```powershell
# Ver emuladores disponibles
emulator -list-avds

# Crear nuevo emulador
avdmanager create avd -n Pixel5_API34 -k "system-images;android-34;google_apis;x86_64" -d pixel_5

# Iniciar emulador
emulator -avd Pixel5_API34
```

## ⚠️ Problemas Comunes

### "Unavailable on device"
**Causa:** No hay emulador creado o no está iniciado

**Solución:**
1. Verifica en Device Manager si tienes emuladores
2. Si no, créalo siguiendo los pasos arriba
3. Asegúrate de que esté **iniciado** (corriendo) antes de hacer Run

### "HAXM not installed"
**Causa:** Intel HAXM no instalado (solo Intel CPUs)

**Solución:**
- Abre Android Studio → **SDK Manager** → **SDK Tools**
- Marca **Intel x86 Emulator Accelerator (HAXM)**
- Click **Apply**

### "Hyper-V conflict"
**Causa:** Hyper-V y HAXM no pueden correr juntos

**Solución (Windows):**
```powershell
# Opción 1: Deshabilitar Hyper-V (requiere reinicio)
bcdedit /set hypervisorlaunchtype off

# Opción 2: Usar emulador ARM64 en lugar de x86
# En Device Manager, selecciona system-images ARM64
```

## 🎯 Configuración Recomendada

**Device:** Pixel 5  
**System Image:** Android 14 (API 34) - x86_64  
**RAM:** 2048 MB  
**Internal Storage:** 2048 MB  
**Enable Device Frame:** Yes (para ver el frame del teléfono)

## 🚀 Ejecutar la App

Una vez que el emulador esté corriendo:

1. **Desde Android Studio:**
   - Click en **Run ▶** (Mayús+F10)
   - Selecciona tu emulador en el diálogo
   - Wait for build y la app se instalará

2. **Desde línea de comandos:**
   ```powershell
   .\gradlew installDebug
   ```

## 📸 Alternativa: Dispositivo Físico

Si tienes un teléfono Android:

1. Habilita **Opciones de Desarrollador**:
   - Settings → About phone → Tap "Build number" 7 veces
   
2. Habilita **USB Debugging**:
   - Settings → Developer options → USB debugging (ON)
   
3. Conecta por USB y acepta el permiso en el teléfono

4. Verifica conexión:
   ```powershell
   adb devices
   ```

---

**Después de crear el emulador, ejecuta:** `.\push-github.ps1` para subir a GitHub
