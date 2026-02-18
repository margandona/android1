# 💳 Alke Wallet

Aplicación Android de billetera digital con 9 pantallas, desarrollada con **Kotlin**, **XML layouts** y **Clean Architecture**.

## 🚀 Inicio Rápido

### 1. Configurar entorno (PowerShell)
```powershell
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
```

### 2. Compilar
```bash
.\gradlew assembleDebug
```

### 3. Ejecutar
- Abrir Android Studio
- **Tools > Device Manager > Create Device**
- Seleccionar **Pixel 5** + **API 34**
- Click **Run ▶**

## 📱 Pantallas

✓ Splash Screen  
✓ Login/Signup Selector  
✓ Login  
✓ Signup  
✓ Home (con transacciones)  
✓ Home Empty  
✓ Profile  
✓ Send Money  
✓ Request Money  

## 🏗️ Arquitectura

```
presentation/ - UI (Activities)
domain/       - Lógica de negocio
data/         - Repositorios
```

- **MVVM** + ViewBinding
- **Material Design 3**
- **Accesibilidad WCAG 2.1**

## 🛠️ Tech Stack

- Kotlin 1.9.24
- Min SDK 24 | Target SDK 34
- ViewBinding + ConstraintLayout
- Material Components 1.12.0

## 🎨 Design System

**Colores:**
- Primary: `#4ECDC4` (Celeste)
- Secondary: `#44AF69` (Verde)

**Espaciado:** 8dp, 16dp, 24dp  
**Tipografía:** Roboto Bold/Regular

## 📱 Crear Emulador

**Android Studio:**
```
Tools > Device Manager > Create Device
→ Pixel 5 → Android 14 (API 34) → Finish
```

**CLI:**
```bash
avdmanager create avd -n Pixel5_API34 ^
  -k "system-images;android-34;google_apis;x86_64" -d pixel_5
```

## 🐛 Solución de Problemas

### Error JAVA_HOME
```powershell
# PowerShell (temporal)
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
$env:Path="$env:JAVA_HOME\bin;$env:Path"

# Permanente
setx JAVA_HOME "C:\Program Files\Android\Android Studio\jbr"
```

### Emulador no aparece
1. Verifica que HAXM/Hyper-V estén habilitados
2. Revisa Device Manager en Android Studio
3. Prueba crear un nuevo AVD

### Build falla
```bash
.\gradlew clean
.\gradlew assembleDebug --stacktrace
```

## 📂 Estructura

```
app/src/main/
├── java/com/example/actividad4/
│   ├── presentation/    # Activities
│   ├── domain/          # Use cases
│   └── data/            # Repositories
└── res/
    ├── layout/          # XML layouts
    ├── drawable/        # Icons
    └── values/          # Strings, colors, dimens
```

## 🔄 Flujo de Navegación

```
Splash (3s) → Selector → Login → Home
                           ↓      ↓
                        Signup    ├─ Send Money
                                  ├─ Request Money  
                                  └─ Profile
```

## 📝 Comandos Útiles

```bash
# Compilar
.\gradlew assembleDebug

# Limpiar
.\gradlew clean

# Listar tareas
.\gradlew tasks

# Instalar en dispositivo
.\gradlew installDebug

# Ver dependencias
.\gradlew dependencies
```

## 🎯 Features

- ✓ Clean Architecture
- ✓ MVVM Pattern
- ✓ ViewBinding
- ✓ Material Design 3
- ✓ TalkBack compatible
- ✓ WCAG 2.1 AA contrast
- ✓ Responsive layouts
- ✓ Navigation simulation

## 👨‍💻 Autor

**Margandona**  
GitHub: [@margandona](https://github.com/margandona)  
Repo: [android1](https://github.com/margandona/android1)

## 📄 Licencia

MIT - Proyecto académico Bootcamp Android

## 📚 Recursos

- [Android Docs](https://developer.android.com)
- [Material Design](https://m3.material.io)
- [Kotlin](https://kotlinlang.org)

---

**Nota:** Proyecto UI sin backend. Ideal para aprender arquitectura Android.

## 🚀 Subir a GitHub

```bash
cd "C:\Users\marga\Desktop\NeekWorld\boot android\Nueva carpeta\trabajo 4"

# Inicializar Git
git init

# Agregar archivos
git add .

# Commit inicial
git commit -m "feat: Initial commit - Alke Wallet Android App"

# Conectar con GitHub
git remote add origin https://github.com/margandona/android1.git

# Subir
git branch -M main
git push -u origin main
```

### Desde Android Studio:
1. **VCS > Create Git Repository**
2. **Git > Commit** (selecciona todos los archivos)
3. **Git > GitHub > Share Project on GitHub**
4. Nombre: `android1`
5. Click **Share**
