# Script para subir el proyecto a GitHub

Write-Host "`n=====================================" -ForegroundColor Cyan
Write-Host "  Subir Alke Wallet a GitHub" -ForegroundColor Cyan
Write-Host "=====================================`n" -ForegroundColor Cyan

$repoUrl = "https://github.com/margandona/android1.git"

# 1. Verificar Git
Write-Host "[1/5] Verificando Git..." -ForegroundColor Yellow
try {
    $gitVersion = git --version
    Write-Host "✓ $gitVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ ERROR: Git no está instalado" -ForegroundColor Red
    Write-Host "  Descarga Git desde: https://git-scm.com/download/win" -ForegroundColor Yellow
    exit 1
}

# 2. Inicializar repositorio
Write-Host "`n[2/5] Inicializando repositorio..." -ForegroundColor Yellow
if (Test-Path ".git") {
    Write-Host "✓ Repositorio Git ya existe" -ForegroundColor Green
} else {
    git init
    Write-Host "✓ Repositorio Git inicializado" -ForegroundColor Green
}

# 3. Agregar archivos
Write-Host "`n[3/5] Agregando archivos..." -ForegroundColor Yellow
git add .
Write-Host "✓ Archivos agregados al staging" -ForegroundColor Green

# 4. Commit
Write-Host "`n[4/5] Creando commit..." -ForegroundColor Yellow
git commit -m "feat: Initial commit - Alke Wallet Android App

- 9 pantallas implementadas (Splash, Login, Signup, Home, Profile, etc.)
- Clean Architecture + MVVM
- Material Design 3
- ViewBinding
- Accesibilidad WCAG 2.1
- Kotlin + XML layouts"

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Commit creado exitosamente" -ForegroundColor Green
} else {
    Write-Host "✗ Error al crear commit" -ForegroundColor Red
    exit 1
}

# 5. Push a GitHub
Write-Host "`n[5/5] Subiendo a GitHub..." -ForegroundColor Yellow
Write-Host "Repositorio: $repoUrl`n" -ForegroundColor Gray

# Verificar remote
$remotes = git remote
if ($remotes -notcontains "origin") {
    git remote add origin $repoUrl
    Write-Host "✓ Remote 'origin' agregado" -ForegroundColor Green
}

# Configurar branch
git branch -M main

# Push
Write-Host "`nSubiendo archivos (puede tardar un momento)...`n" -ForegroundColor Gray
git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Host "`n=====================================" -ForegroundColor Green
    Write-Host "  ✓ PROYECTO SUBIDO EXITOSAMENTE" -ForegroundColor Green
    Write-Host "=====================================`n" -ForegroundColor Green
    Write-Host "Ver en: https://github.com/margandona/android1`n" -ForegroundColor Cyan
} else {
    Write-Host "`n=====================================" -ForegroundColor Yellow
    Write-Host "  ⚠ ATENCIÓN" -ForegroundColor Yellow
    Write-Host "=====================================`n" -ForegroundColor Yellow
    Write-Host "Si el push falló, puede ser porque:" -ForegroundColor White
    Write-Host "1. El repositorio no existe en GitHub" -ForegroundColor Gray
    Write-Host "   → Créalo primero en https://github.com/new" -ForegroundColor Gray
    Write-Host "2. No tienes permisos de acceso" -ForegroundColor Gray
    Write-Host "   → Verifica tu autenticación con GitHub" -ForegroundColor Gray
    Write-Host "3. El repositorio ya tiene contenido" -ForegroundColor Gray
    Write-Host "   → Usa: git pull origin main --allow-unrelated-histories`n" -ForegroundColor Gray
}
