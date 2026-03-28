@echo off
echo ========================================
echo Diagnostic de connexion MySQL
echo ========================================
echo.

echo 1. Vérification du service MySQL...
sc query MySQL80 >nul 2>&1
if %errorlevel%==0 (
    echo [OK] Service MySQL80 trouve
) else (
    sc query MySQL >nul 2>&1
    if %errorlevel%==0 (
        echo [OK] Service MySQL trouve
    ) else (
        echo [ERREUR] Service MySQL non trouve
        echo Solution: Installez XAMPP ou demarrez MySQL
    )
)
echo.

echo 2. Test de connexion a MySQL...
mysql -u root -e "SELECT 1" 2>nul
if %errorlevel%==0 (
    echo [OK] Connexion MySQL reussie
) else (
    echo [ERREUR] Connexion MySQL impossible
    echo Verifiez que MySQL est demarre
)
echo.

echo 3. Creation de la base de donnees...
mysql -u root -e "CREATE DATABASE IF NOT EXISTS security_db" 2>nul
if %errorlevel%==0 (
    echo [OK] Base de donnees security_db creee
) else (
    echo [ERREUR] Creation de la base impossible
)
echo.

echo 4. Affichage des bases existantes...
mysql -u root -e "SHOW DATABASES" 2>nul
echo.

echo ========================================
echo Diagnostic termine
echo ========================================
pause