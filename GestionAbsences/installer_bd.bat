@echo off
echo ========================================
echo   Installation Base de Donnees
echo ========================================
echo.

set MYSQL_PATH=mysql

echo Execution du script SQL...
%MYSQL_PATH% -u root -p < sql\schema.sql
%MYSQL_PATH% -u root -p suivi_absences_db < sql\data.sql

echo.
echo Base de donnees creee avec succes!
pause
