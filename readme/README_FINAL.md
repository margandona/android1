# 💳 Alke Wallet - Android Application

<div align="center">

![Android](https://img.shields.io/badge/Android-7.0%2B-green?logo=android)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9.24-blue?logo=kotlin)
![API](https://img.shields.io/badge/API-24%2B-brightgreen)
![License](https://img.shields.io/badge/License-MIT-yellow)

**Billetera digital Android con 9 pantallas · Clean Architecture · Material Design 3**

[Características](#-características) • [Instalación](#-instalación) • [Pantallas](#-pantallas) • [Arquitectura](#️-arquitectura)

</div>

---

## 📱 Descripción

**Alke Wallet** es una aplicación Android nativa que demuestra las **mejores prácticas de desarrollo móvil** con una interfaz completa de billetera digital. Desarrollada con **Kotlin**, **XML layouts** y siguiendo los principios de **Clean Architecture**, **SOLID** y **Material Design 3**.

> **Nota:** Este es un proyecto académico centrado en UI/UX. No incluye backend real ni autenticación, pero implementa toda la arquitectura y navegación simulada.

## ✨ Características

### 🎨 Pantallas Implementadas (9)

| Pantalla | Descripción | Estado |
|----------|-------------|--------|
| **Splash** | Pantalla de inicio con logo y animación | ✅ |
| **Login/Signup Selector** | Selector inicial con dos botones | ✅ |
| **Login** | Formulario de inicio de sesión | ✅ |
| **Signup** | Formulario de registro con validación | ✅ |
| **Home** | Dashboard con balance y transacciones | ✅ |
| **Home Empty** | Estado vacío sin transacciones | ✅ |
| **Profile** | Perfil de usuario con opciones | ✅ |
| **Send Money** | Pantalla para enviar dinero | ✅ |
| **Request Money** | Pantalla para solicitar dinero | ✅ |

### 🏗️ Arquitectura y Patrones

- ✅ **Clean Architecture** (presentation, domain, data)
- ✅ **MVVM Pattern** con ViewModels
- ✅ **ViewBinding** type-safe
- ✅ **Repository Pattern** para datos
- ✅ **Use Cases** para lógica de negocio
- ✅ **Material Components** 3.0
- ✅ **SOLID Principles**

### ♿ Accesibilidad (WCAG 2.1 AA)

- ✅ **TalkBack** compatible con contentDescriptions
- ✅ Targets táctiles mínimos de **48dp**
- ✅ Contraste de colores **WCAG 2.1 AA** compliant
- ✅ Escalado de fuentes con **sp** (scalable pixels)
- ✅ Labels asociados a inputs con TextInputLayout
- ✅ Orden de navegación por teclado correcto

## 🛠️ Stack Tecnológico

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Kotlin** | 1.9.24 | Lenguaje principal |
| **Gradle** | 8.9 | Build system |
| **Min SDK** | 24 (Android 7.0) | Compatibilidad mínima |
| **Target SDK** | 34 (Android 14) | Target actual |
| **Material Components** | 1.12.0 | UI Components |
| **ConstraintLayout** | 2.1.4 | Layouts responsive |
| **ViewBinding** | Enabled | Type-safe view access |

## 🚀 Instalación

### Prerrequisitos

- **Android Studio** Hedgehog (2023.1.1) o superior
- **JDK 21** (incluido con Android Studio)
- **Android SDK** API Level 34
- **Git** (para clonar)

### Pasos de Instalación

```bash
# 1. Clonar el repositorio
git clone https://github.com/margandona/android1.git
cd android1
```

```powershell
# 2. Configurar JAVA_HOME (Windows PowerShell)
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
```

```bash
# 3. Compilar el proyecto
.\gradlew assembleDebug
```

### Abrir en Android Studio

1. **File** → **Open**
2. Selecciona la carpeta del proyecto
3. Espera a que Gradle sincronice
4. Click en **Run ▶** (Mayús+F10)

## 📱 Configurar Emulador

### Método Rápido (Android Studio)

1. **Tools** → **Device Manager**
2. **Create Device** → **Pixel 5** → **Next**
3. **Android 14 (API 34)** → **Download** (si es necesario) → **Next**
4. **Finish**
5. Click en ▶ para iniciar el emulador

Ver guía completa: [`EMULATOR_SETUP.md`](EMULATOR_SETUP.md)

### Método CLI

```bash
# Crear AVD
avdmanager create avd -n Pixel5_API34 \
  -k "system-images;android-34;google_apis;x86_64" -d pixel_5

# Iniciar emulador
emulator -avd Pixel5_API34
```

## 📂 Estructura del Proyecto

```
app/
├── src/main/
│   ├── java/com/example/actividad4/
│   │   ├── presentation/              # 🎨 Capa de UI
│   │   │   ├── splash/               # SplashActivity
│   │   │   ├── selector/             # LoginSignupSelectorActivity
│   │   │   ├── login/                # LoginActivity
│   │   │   ├── signup/               # SignupActivity
│   │   │   ├── home/                 # HomeActivity
│   │   │   ├── profile/              # ProfileActivity
│   │   │   ├── send/                 # SendMoneyActivity
│   │   │   └── request/              # RequestMoneyActivity
│   │   │
│   │   ├── domain/                    # 💼 Lógica de negocio
│   │   │   ├── models/               # Transaction, User
│   │   │   └── usecases/             # GetTransactionsUseCase
│   │   │
│   │   └── data/                      # 💾 Datos
│   │       └── repository/           # TransactionRepository
│   │
│   └── res/
│       ├── layout/                    # XML layouts
│       ├── drawable/                  # Icons & backgrounds
│       ├── values/
│       │   ├── colors.xml            # Color palette
│       │   ├── strings.xml           # Localized strings
│       │   ├── dimens.xml            # Dimensions
│       │   ├── styles.xml            # Reusable styles
│       │   └── themes.xml            # Material theme
│       └── values-night/              # Dark theme (optional)
```

## 🎨 Design System

### Paleta de Colores

```kotlin
Primary      #4ECDC4  // Celeste principal
Secondary    #44AF69  // Verde acciones
Background   #F7F7F7  // Fondo claro
Surface      #FFFFFF  // Cards/superficies
Error        #F45B69  // Errores
OnPrimary    #FFFFFF  // Texto sobre primary
```

### Tipografía

- **Display**: Roboto Bold 24sp
- **Title**: Roboto Medium 20sp
- **Body**: Roboto Regular 16sp
- **Caption**: Roboto Regular 14sp

### Espaciado

```xml
spacing_xs   4dp
spacing_sm   8dp
spacing_md   16dp
spacing_lg   24dp
spacing_xl   32dp
```

## 🔄 Flujo de Navegación

```mermaid
graph TD
    A[Splash 3s] --> B[Login/Signup Selector]
    B --> C[Login]
    B --> D[Signup]
    C --> E[Home]
    D --> E
    E --> F[Send Money]
    E --> G[Request Money]
    E --> H[Profile]
```

## 📝 Comandos Útiles

```bash
# Compilar APK debug
.\gradlew assembleDebug

# Limpiar build
.\gradlew clean

# Instalar en dispositivo
.\gradlew installDebug

# Ver todas las tareas
.\gradlew tasks

# Ver dependencias
.\gradlew app:dependencies

# Ejecutar tests
.\gradlew test
```

## 🐛 Solución de Problemas

### Error: "JAVA_HOME is set to an invalid directory"

```powershell
# PowerShell (sesión actual)
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
$env:Path="$env:JAVA_HOME\bin;$env:Path"

# Persistente (reiniciar terminal después)
setx JAVA_HOME "C:\Program Files\Android\Android Studio\jbr"
```

### Error: "Unavailable on device"

**Causa:** No hay emulador iniciado

**Solución:** 
1. Abre Device Manager en Android Studio
2. Crea o inicia un emulador
3. Espera a que arranque completamente

Ver: [`EMULATOR_SETUP.md`](EMULATOR_SETUP.md)

### Build falla con errores de Gradle

```bash
# Limpiar y reconstruir
.\gradlew clean
.\gradlew assembleDebug --stacktrace --info
```

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea un branch (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add: AmazingFeature'`)
4. Push al branch (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 👨‍💻 Autor

**Margandona**

- 🌐 GitHub: [@margandona](https://github.com/margandona)
- 📧 Proyecto: [android1](https://github.com/margandona/android1)

## 📄 Licencia

Este proyecto está bajo la licencia **MIT** - ver el archivo [LICENSE](LICENSE) para más detalles.

> **Disclaimer:** Este es un proyecto académico del Bootcamp Android. No incluye autenticación real, backend o persistencia de datos. Es ideal para aprender arquitectura Android y diseño de interfaces.

## 📚 Recursos y Referencias

- [📖 Android Documentation](https://developer.android.com)
- [🎨 Material Design 3](https://m3.material.io)
- [🔷 Kotlin Docs](https://kotlinlang.org/docs/home.html)
- [♿ WCAG 2.1 Guidelines](https://www.w3.org/WAI/WCAG21/quickref/)
- [🏗️ Android Architecture Guide](https://developer.android.com/topic/architecture)

## 🎯 Roadmap

- [ ] Implementar Navigation Component
- [ ] Agregar animaciones de transición
- [ ] Dark Theme completo
- [ ] Unit tests (JUnit 5)
- [ ] UI tests (Espresso)
- [ ] CI/CD con GitHub Actions
- [ ] Persistencia local (Room)
- [ ] Internacionalización (i18n)
- [ ] Biometric authentication
- [ ] Deep linking

## 📸 Screenshots

_(Agregar capturas de pantalla después de ejecutar la app)_

| Splash | Login | Home |
|--------|-------|------|
| Coming soon | Coming soon | Coming soon |

---

<div align="center">

⭐ Si te gusta este proyecto, dale una estrella en GitHub ⭐

**Desarrollado con ❤️ usando Kotlin y Material Design**

</div>
