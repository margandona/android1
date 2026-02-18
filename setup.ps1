# 🚀 Script de Configuración - Alke Wallet

Write-Host "======================================" -ForegroundColor Cyan
Write-Host "  Configurando Alke Wallet Project" -ForegroundColor Cyan
Write-Host "======================================`n" -ForegroundColor Cyan

# 1. Configurar JAVA_HOME
Write-Host "[1/4] Configurando JAVA_HOME..." -ForegroundColor Yellow
$javaPath = "C:\Program Files\Android\Android Studio\jbr"

if (Test-Path $javaPath) {
    $env:JAVA_HOME = $javaPath
    $env:Path = "$env:JAVA_HOME\bin;$env:Path"
    Write-Host "✓ JAVA_HOME configurado: $env:JAVA_HOME" -ForegroundColor Green
} else {
    Write-Host "✗ ERROR: No se encontró JBR de Android Studio" -ForegroundColor Red
    Write-Host "  Por favor instala Android Studio primero" -ForegroundColor Red
    exit 1
}

# 2. Verificar Java
Write-Host "`n[2/4] Verificando Java..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ ERROR: Java no disponible" -ForegroundColor Red
    exit 1
}

# 3. Limpiar build anterior
Write-Host "`n[3/4] Limpiando builds anteriores..." -ForegroundColor Yellow
if (Test-Path ".\gradlew.bat") {
    .\gradlew clean --no-daemon 2>&1 | Out-Null
    Write-Host "✓ Build anterior limpiado" -ForegroundColor Green
} else {
    Write-Host "✗ ERROR: gradlew.bat no encontrado" -ForegroundColor Red
    exit 1
}

# 4. Compilar proyecto
Write-Host "`n[4/4] Compilando proyecto..." -ForegroundColor Yellow
Write-Host "Esto puede tardar varios minutos la primera vez...`n" -ForegroundColor Gray

.\gradlew assembleDebug --no-daemon

if ($LASTEXITCODE -eq 0) {
    Write-Host "`n======================================" -ForegroundColor Green
    Write-Host "  ✓ COMPILACIÓN EXITOSA" -ForegroundColor Green
    Write-Host "======================================" -ForegroundColor Green
    Write-Host "`nEl APK se encuentra en:" -ForegroundColor Cyan
    Write-Host "app\build\outputs\apk\debug\app-debug.apk`n" -ForegroundColor White

    Write-Host "Próximos pasos:" -ForegroundColor Cyan
    Write-Host "1. Abre Android Studio" -ForegroundColor White
    Write-Host "2. Ve a Tools > Device Manager" -ForegroundColor White
    Write-Host "3. Crea un nuevo emulador (Pixel 5, API 34)" -ForegroundColor White
    Write-Host "4. Click en Run ▶ para ejecutar la app`n" -ForegroundColor White
} else {
    Write-Host "`n======================================" -ForegroundColor Red
    Write-Host "  ✗ ERROR DE COMPILACIÓN" -ForegroundColor Red
    Write-Host "======================================" -ForegroundColor Red
    Write-Host "`nRevisa los errores arriba`n" -ForegroundColor Yellow
    exit 1
}
