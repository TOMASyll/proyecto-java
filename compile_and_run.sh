#!/bin/bash

################################################################################
#
# Script para compilar y ejecutar la aplicación CRUD de Productos
# Sistema operativo: Linux / macOS
#
################################################################################

clear

echo ""
echo "╔════════════════════════════════════════════════════════════════╗"
echo "║          COMPILAR Y EJECUTAR - CRUD PRODUCTOS                 ║"
echo "║          SQLite + Arquitectura SOLID                          ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

# Verificar que estamos en el directorio correcto
if [ ! -d "src" ]; then
    echo ""
    echo "❌ ERROR: Este script debe ejecutarse desde la carpeta \"proyecto-java\""
    echo "   Estructura esperada:"
    echo "   proyecto-java/"
    echo "   ├── src/"
    echo "   ├── lib/"
    echo "   └── compile_and_run.sh"
    echo ""
    exit 1
fi

# Verificar que existe la carpeta lib
if [ ! -d "lib" ]; then
    echo ""
    echo "❌ ERROR: No existe la carpeta \"lib\""
    echo "   Por favor, crea la carpeta y descarga sqlite-jdbc-3.45.0.0.jar"
    echo ""
    exit 1
fi

# Verificar que existe el JAR de SQLite
if [ ! -f "lib/sqlite-jdbc-3.45.0.0.jar" ]; then
    echo ""
    echo "⚠️  ADVERTENCIA: No se encontró sqlite-jdbc-3.45.0.0.jar en lib/"
    echo ""
    echo "   Debes descargar el JAR de:"
    echo "   https://github.com/xerial/sqlite-jdbc/releases"
    echo ""
    echo "   O descarga directamente:"
    echo "   https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.0.0/sqlite-jdbc-3.45.0.0.jar"
    echo ""
    echo "   Coloca el JAR en: proyecto-java/lib/"
    echo ""
    exit 1
fi

# Cambiar a carpeta src
cd src

echo "✓ Directorio correcto: $(pwd)"
echo ""

################################################################################
# COMPILACIÓN
################################################################################

echo ""
echo "╔════════════════════════════════════════════════════════════════╗"
echo "║                    COMPILANDO...                              ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

echo "Compilando archivos Java..."
echo ""

# Compilar todos los archivos Java
javac -cp ".:../lib/*" \
    Main.java \
    util/DatabaseConnection.java \
    model/Producto.java \
    repository/ProductoRepository.java \
    repository/ProductoRepositoryImpl.java \
    service/ProductoService.java \
    service/ProductoServiceImpl.java \
    controller/ProductoController.java \
    threads/ThreadBasico.java \
    threads/RunnableDemo.java \
    threads/SincronizacionDemo.java \
    threads/ExecutorDemo.java \
    threads/JoinSleepDemo.java

if [ $? -ne 0 ]; then
    echo ""
    echo "❌ ERROR en la compilación"
    echo ""
    echo "Posibles causas:"
    echo "- sqlite-jdbc-3.45.0.0.jar no está en lib/"
    echo "- Hay errores de sintaxis en el código"
    echo "- No tienes JDK instalado"
    echo ""
    cd ..
    exit 1
fi

echo "✓ Compilación completada exitosamente"
echo ""

################################################################################
# EJECUCIÓN
################################################################################

echo "╔════════════════════════════════════════════════════════════════╗"
echo "║                  EJECUTANDO APLICACIÓN...                     ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

java -cp ".:../lib/*" Main

# Volver a la carpeta original
cd ..

echo ""
echo "✓ Ejecución finalizada"
echo ""
