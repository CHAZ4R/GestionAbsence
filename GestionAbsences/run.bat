@echo off
REM Script de lancement complet - Suivi des Absences
REM Executer avec: run.bat

chcp 65001 >nul
cls
echo ================================
echo   Suivi des Absences - Setup
echo ================================
echo.

echo [1/4] Verification de MySQL...
tasklist /FI "IMAGENAME eq mysqld.exe" 2>NUL | find /I /N "mysqld.exe">NUL
if "%ERRORLEVEL%"=="1" (
    echo ATTENTION: MySQL ne semble pas etre demarre!
    echo Demarrez MySQL et relancez ce script.
    pause
)

echo [2/4] Configuration de la base de donnees...
echo   - Execution de schema.sql et data.sql...

REM Executer les scripts SQL (mot de passe vide par defaut)
mysql -u root < sql\schema.sql 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] schema.sql
) else (
    echo     [ERREUR] Echec de schema.sql
    echo     Verifiez que MySQL est demarre
    pause
)

mysql -u root < sql\data.sql 2>nul
if %ERRORLEVEL% EQU 0 (
    echo     [OK] data.sql
) else (
    echo     [ERREUR] Echec de data.sql
    pause
)

echo [3/4] Compilation du projet...
call mvn clean compile -q
if %ERRORLEVEL% EQU 0 (
    echo   [OK] Compilation reussie
) else (
    echo   [ERREUR] Echec de la compilation
    pause
    exit /b 1
)

echo [4/4] Lancement de l'application...
echo.
echo === COMPTES DE TEST ===
echo Admin:      admin / admin123
echo Professeur: mtrabelsi / prof123
echo Etudiant:   ygharbi / etudiant123
echo ========================
echo.

call mvn exec:java -Dexec.mainClass="tn.edu.faculte.Application"
