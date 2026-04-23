╔══════════════════════════════════════════════════════════════════════════════╗
║                   APLICACIÓN CRUD DE PRODUCTOS                               ║
║                   SQLite + Arquitectura SOLID en Java 17                      ║
╚══════════════════════════════════════════════════════════════════════════════╝

════════════════════════════════════════════════════════════════════════════════
1. ESTRUCTURA DEL PROYECTO
════════════════════════════════════════════════════════════════════════════════

proyecto-java/
├── src/
│   ├── Main.java                          # Punto de entrada
│   ├── util/
│   │   └── DatabaseConnection.java        # Singleton, conexión SQLite
│   ├── model/
│   │   └── Producto.java                  # Modelo de datos
│   ├── repository/
│   │   ├── ProductoRepository.java        # Interfaz
│   │   └── ProductoRepositoryImpl.java     # Implementación (JDBC)
│   ├── service/
│   │   ├── ProductoService.java           # Interfaz
│   │   └── ProductoServiceImpl.java        # Implementación (validaciones)
│   ├── controller/
│   │   └── ProductoController.java        # Interfaz de usuario (menú)
│   └── threads/
│       ├── ThreadBasico.java              # Ejercicio Threads 1
│       ├── RunnableDemo.java              # Ejercicio Threads 2
│       ├── SincronizacionDemo.java        # Ejercicio Threads 3
│       ├── ExecutorDemo.java              # Ejercicio Threads 4
│       └── JoinSleepDemo.java             # Ejercicio Threads 5
├── lib/
│   ├── sqlite-jdbc-3.45.0.0.jar          # Driver SQLite (DESCARGA NECESARIA)
│   └── INSTRUCCIONES_SQLITE.txt           # Instrucciones detalladas
├── compile_and_run.bat                   # Script Windows (todo automatizado)
├── README.md                              # Este archivo
└── schema.sql                             # Script SQL (opcional)

════════════════════════════════════════════════════════════════════════════════
2. REQUISITOS
════════════════════════════════════════════════════════════════════════════════

- Java Development Kit (JDK) 17 o superior
  Verifica con: java -version
  
- sqlite-jdbc-3.45.0.0.jar (descargar de GitHub)
  Lee: lib/INSTRUCCIONES_SQLITE.txt para instrucciones detalladas

════════════════════════════════════════════════════════════════════════════════
3. INICIO RÁPIDO (WINDOWS)
════════════════════════════════════════════════════════════════════════════════

OPCIÓN 1: Usando el script automatizado (RECOMENDADO)
───────────────────────────────────────────────────
1. Descarga sqlite-jdbc-3.45.0.0.jar a la carpeta lib/
2. Haz doble clic en: compile_and_run.bat
3. ¡Listo! La aplicación se abre automáticamente

OPCIÓN 2: Comandos manuales
────────────────────────────
cd src
javac -cp ".;../lib/*" Main.java util/*.java model/*.java repository/*.java service/*.java controller/*.java threads/*.java
java -cp ".;../lib/*" Main

════════════════════════════════════════════════════════════════════════════════
4. INICIO RÁPIDO (LINUX/MAC)
════════════════════════════════════════════════════════════════════════════════

cd src
javac -cp ".:../lib/*" Main.java util/*.java model/*.java repository/*.java service/*.java controller/*.java threads/*.java
java -cp ".:../lib/*" Main

(Nota: usa ":" en lugar de ";" como separador en el classpath)

════════════════════════════════════════════════════════════════════════════════
5. FUNCIONALIDADES DEL CRUD
════════════════════════════════════════════════════════════════════════════════

Menú Principal:
  1. Agregar producto      → Crear nuevo producto con validaciones
  2. Ver todos             → Mostrar tabla de todos los productos
  3. Buscar por ID         → Encontrar un producto específico
  4. Actualizar producto   → Modificar datos de un producto existente
  5. Eliminar producto     → Borrar un producto con confirmación
  6. Buscar por nombre     → Búsqueda parcial (case-insensitive)
  0. Salir                 → Salir de la aplicación

Validaciones Implementadas:
  ✓ Nombre no vacío
  ✓ Precio > 0
  ✓ Cantidad >= 0
  ✓ ID válido
  ✓ Búsqueda por nombre flexible

════════════════════════════════════════════════════════════════════════════════
6. PRINCIPIOS SOLID IMPLEMENTADOS
════════════════════════════════════════════════════════════════════════════════

✓ SINGLE RESPONSIBILITY
  - DatabaseConnection: solo gestiona conexión
  - Producto: solo representa datos
  - ProductoController: solo interfaz de usuario
  - ProductoService: solo lógica de negocio
  
✓ OPEN/CLOSED
  - ProductoRepositoryImpl puede ser reemplazada sin cambiar código cliente
  - Nuevas implementaciones de ProductoRepository son posibles
  
✓ LISKOV SUBSTITUTION
  - ProductoRepositoryImpl respeta el contrato de ProductoRepository
  - ProductoServiceImpl respeta el contrato de ProductoService
  
✓ INTERFACE SEGREGATION
  - Interfaces específicas y funcionales
  - No hay métodos innecesarios en las interfaces
  
✓ DEPENDENCY INVERSION
  - Se inyectan dependencias por constructor
  - Se depende de interfaces, no de clases concretas

════════════════════════════════════════════════════════════════════════════════
7. BASE DE DATOS
════════════════════════════════════════════════════════════════════════════════

Base de Datos: SQLite (archivo local "proyecto_java.db")

Tabla: productos
  - id (INTEGER PRIMARY KEY AUTOINCREMENT)
  - nombre (TEXT NOT NULL)
  - precio (REAL NOT NULL)
  - cantidad (INTEGER NOT NULL)

La tabla se crea automáticamente en la primera ejecución.

════════════════════════════════════════════════════════════════════════════════
8. SOLUCIÓN DE PROBLEMAS
════════════════════════════════════════════════════════════════════════════════

PROBLEMA: "java.lang.ClassNotFoundException: org.sqlite.JDBC"
SOLUCIÓN: 
  1. Verifica que sqlite-jdbc-3.45.0.0.jar esté en lib/
  2. Compila con: javac -cp ".;../lib/*" ...
  3. Ejecuta con: java -cp ".;../lib/*" Main

PROBLEMA: "Error: Could not find or load main class Main"
SOLUCIÓN:
  1. Verifica estar en la carpeta "src" al compilar
  2. Usa Main (sin .class) al ejecutar java

PROBLEMA: "No se puede crear la BD"
SOLUCIÓN:
  1. Verifica permisos de escritura en la carpeta src
  2. Verifica que no haya otro proceso usando proyecto_java.db

════════════════════════════════════════════════════════════════════════════════
9. EJERCICIOS DE THREADS
════════════════════════════════════════════════════════════════════════════════

Incluidos en el proyecto:

1. ThreadBasico.java
   - Concepto básico: crear threads heredando de Thread
   - Ejecutar: java -cp ".:../lib/*" threads.ThreadBasico
   
2. RunnableDemo.java
   - Interfaz Runnable: alternativa a heredar Thread
   - Ejecutar: java -cp ".:../lib/*" threads.RunnableDemo
   
3. SincronizacionDemo.java
   - Sincronización: evitar race conditions
   - Cuenta bancaria segura con múltiples threads
   - Ejecutar: java -cp ".:../lib/*" threads.SincronizacionDemo
   
4. ExecutorDemo.java
   - ExecutorService: pool de threads administrado
   - 10 tareas con 3 threads concurrentes
   - Ejecutar: java -cp ".:../lib/*" threads.ExecutorDemo
   
5. JoinSleepDemo.java
   - join() y sleep(): coordinación de threads
   - Tareas secuenciales con demoras
   - Ejecutar: java -cp ".:../lib/*" threads.JoinSleepDemo

════════════════════════════════════════════════════════════════════════════════
10. CONTACTO Y SOPORTE
════════════════════════════════════════════════════════════════════════════════

Si tienes problemas:
1. Lee lib/INSTRUCCIONES_SQLITE.txt
2. Verifica que compilas desde la carpeta "src"
3. Asegúrate de tener el classpath correcto (-cp ".;../lib/*")
4. Revisa que el JDK 17+ esté instalado (java -version)

════════════════════════════════════════════════════════════════════════════════

¡Disfruta aprendiendo arquitectura SOLID con Java! 🚀

════════════════════════════════════════════════════════════════════════════════
