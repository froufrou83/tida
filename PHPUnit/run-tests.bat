@echo off
cd /d "%~dp0"
php\php.exe tool\phpunit.phar tests\AuthBasicTest.php
pause
