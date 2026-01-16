#!/usr/bin/env pwsh
# Script de lancement complet - Suivi des Absences
# Executer avec: .\run.ps1

Write-Host "================================" -ForegroundColor Cyan
Write-Host "  Suivi des Absences - Setup   " -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan
Write-Host ""

# 1. Verification de MySQL
Write-Host "[1/4] Verification de MySQL..." -ForegroundColor Yellow
$mysqlRunning = Get-Process mysql* -ErrorAction SilentlyContinue
if (-not $mysqlRunning) {
    Write-Host "ATTENTION: MySQL ne semble pas etre demarre!" -ForegroundColor Red
    Write-Host "Demarrez MySQL et relancez ce script." -ForegroundColor Red
    Read-Host "Appuyez sur Entree pour continuer quand meme ou Ctrl+C pour annuler"
}

# 2. Configuration de la base de donnees
Write-Host "[2/4] Configuration de la base de donnees..." -ForegroundColor Yellow

# Lire les proprietes de la base de donnees
$dbProps = Get-Content "src\main\resources\database.properties"
$dbUser = ($dbProps | Select-String "db.user=").ToString().Split("=")[1]
$dbPass = ($dbProps | Select-String "db.pass=").ToString().Split("=")[1]

Write-Host "Utilisateur MySQL: $dbUser" -ForegroundColor Gray

# Executer les scripts SQL
$env:MYSQL_PWD = $dbPass
$sqlFiles = "sql\schema.sql", "sql\data.sql"

foreach ($sqlFile in $sqlFiles) {
    Write-Host "  - Execution de $sqlFile..." -ForegroundColor Gray
    Get-Content $sqlFile | mysql -u $dbUser 2>&1 | Out-Null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "    [OK] $sqlFile" -ForegroundColor Green
    } else {
        Write-Host "    [ERREUR] Echec de $sqlFile" -ForegroundColor Red
        Write-Host "    Verifiez que MySQL est demarre et que les identifiants sont corrects" -ForegroundColor Red
        Write-Host "    Mot de passe MySQL actuel: '$dbPass'" -ForegroundColor Gray
        Read-Host "Appuyez sur Entree pour continuer quand meme"
    }
}
Remove-Item Env:\MYSQL_PWD -ErrorAction SilentlyContinue

# 3. Compilation Maven
Write-Host "[3/4] Compilation du projet..." -ForegroundColor Yellow
mvn clean compile -q
if ($LASTEXITCODE -eq 0) {
    Write-Host "  [OK] Compilation reussie" -ForegroundColor Green
} else {
    Write-Host "  [ERREUR] Echec de la compilation" -ForegroundColor Red
    Read-Host "Appuyez sur Entree pour quitter"
    exit 1
}

# 4. Lancement de l'application
Write-Host "[4/4] Lancement de l'application..." -ForegroundColor Yellow
Write-Host ""
Write-Host "=== COMPTES DE TEST ===" -ForegroundColor Cyan
Write-Host "Admin:      admin / admin123" -ForegroundColor White
Write-Host "Professeur: mtrabelsi / prof123" -ForegroundColor White
Write-Host "Etudiant:   ygharbi / etudiant123" -ForegroundColor White
Write-Host "========================" -ForegroundColor Cyan
Write-Host ""

mvn exec:java '-Dexec.mainClass=tn.edu.faculte.Application'
