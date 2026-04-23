@echo off
REM ============================================================================
REM Script para compilar y ejecutar la aplicación integrada:
REM - CRUD de Productos
REM - Simulador de Carreras de Caballos
REM ============================================================================

setlocal enabledelayedexpansion

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║     COMPILAR Y EJECUTAR - SISTEMA INTEGRADO                   ║
echo ║     • Productos + Base de Datos                               ║
echo ║     • Carreras de Caballos (Threading)                        ║
echo ║     • Arquitectura: SOLID + Concurrencia                      ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

REM Verificar que estamos en el directorio correcto
if not exist "src" (
    echo.
    echo ❌ ERROR: Este script debe ejecutarse desde la carpeta "proyecto-java"
    echo    Estructura esperada:
    echo    proyecto-java/
    echo    ├── src/
    echo    ├── lib/
    echo    └── compile_and_run.bat
    echo.
    pause
    exit /b 1
)

REM Verificar que existe la carpeta lib
if not exist "lib" (
    echo.
    echo ❌ ERROR: No existe la carpeta "lib"
    echo    Por favor, crea la carpeta y descarga sqlite-jdbc-3.45.0.0.jar
    echo.
    pause
    exit /b 1
)

REM Verificar que existe el JAR de SQLite
if not exist "lib\sqlite-jdbc-3.45.0.0.jar" (
    echo.
    echo ⚠️  ADVERTENCIA: No se encontró sqlite-jdbc-3.45.0.0.jar en lib/
    echo.
    echo    Debes descargar el JAR de:
    echo    https://github.com/xerial/sqlite-jdbc/releases
    echo.
    echo    O descarga directamente:
    echo    https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.0.0/sqlite-jdbc-3.45.0.0.jar
    echo.
    echo    Coloca el JAR en: proyecto-java/lib/
    echo.
    pause
    exit /b 1
)

REM Cambiar a carpeta src
cd src

echo ✓ Directorio correcto: %CD%
echo.

REM ============================================================================
REM COMPILACIÓN
REM ============================================================================

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║                    COMPILANDO...                              ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

REM Compilar todos los archivos Java
echo Compilando archivos Java...
echo.

javac -cp ".;..\lib\*" ^
    Main.java ^
    util\DatabaseConnection.java ^
    model\Producto.java ^
    model\ResultadoCarrera.java ^
    repository\ProductoRepository.java ^
    repository\ProductoRepositoryImpl.java ^
    repository\CarreraRepository.java ^
    repository\CarreraRepositoryImpl.java ^
    service\ProductoService.java ^
    service\ProductoServiceImpl.java ^
    service\CarreraService.java ^
    service\CarreraServiceImpl.java ^
    controller\ProductoController.java ^
    simulator\Caballo.java ^
    simulator\Pista.java ^
    simulator\Carrera.java ^
    threads\ThreadBasico.java ^
    threads\RunnableDemo.java ^
    threads\SincronizacionDemo.java ^
    threads\ExecutorDemo.java ^
    threads\JoinSleepDemo.java

if errorlevel 1 (
    echo.
    echo ❌ ERROR en la compilación
    echo.
    echo Posibles causas:
    echo - sqlite-jdbc-3.45.0.0.jar no está en lib/
    echo - Hay errores de sintaxis en el código
    echo - No tienes JDK instalado
    echo.
    cd ..
    pause
    exit /b 1
)

echo ✓ Compilación completada exitosamente
echo.

REM ============================================================================
REM EJECUCIÓN
REM ============================================================================

echo ╔════════════════════════════════════════════════════════════════╗
echo ║                  EJECUTANDO APLICACIÓN...                     ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

java -cp ".;..\lib\*" Main

REM Volver a la carpeta original
cd ..

echo.
echo ✓ Ejecución finalizada
echo.
pause
