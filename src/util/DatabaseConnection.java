package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Single Responsibility (Responsabilidad Única)
 * 
 * Esta clase tiene UNA ÚNICA responsabilidad: gestionar la conexión a la BD.
 * No maneja lógica de negocio ni datos de aplicación.
 * ============================================================================
 */
public class DatabaseConnection {
    // Variable de clase para el patrón Singleton
    private static DatabaseConnection instancia;
    
    // Conexión a la base de datos
    private Connection conexion;
    
    // URL de la base de datos SQLite
    private static final String URL_BD = "jdbc:sqlite:proyecto_java.db";
    
    /**
     * Constructor privado para implementar Singleton.
     * Solo puede ser llamado desde dentro de la clase.
     */
    private DatabaseConnection() {
        inicializarBD();
    }
    
    /**
     * Método sincronizado que devuelve la instancia única de DatabaseConnection.
     * Patrón Singleton thread-safe.
     * 
     * @return la instancia única de DatabaseConnection
     */
    public static synchronized DatabaseConnection obtenerInstancia() {
        // Si la instancia aún no existe, la creamos
        if (instancia == null) {
            instancia = new DatabaseConnection();
        }
        // Devolvemos la instancia única
        return instancia;
    }
    
    /**
     * Inicializa la conexión a SQLite y crea la tabla si no existe.
     */
    private void inicializarBD() {
        try {
            // Cargar el driver JDBC de SQLite
            Class.forName("org.sqlite.JDBC");
            
            // Crear/conectar a la base de datos
            // Si el archivo no existe, SQLite lo crea automáticamente
            conexion = DriverManager.getConnection(URL_BD);
            
            System.out.println("[BD] ✓ Conectado a SQLite: " + URL_BD);
            
            // Crear la tabla de productos si no existe
            crearTabla();
            
        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] No se encontró el driver JDBC de SQLite");
            System.err.println("Descarga sqlite-jdbc-3.45.0.0.jar y colócalo en la carpeta 'lib'");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("[ERROR] No se pudo conectar a la base de datos");
            e.printStackTrace();
        }
    }
    
    /**
     * Crea la tabla de productos si no existe.
     */
    private void crearTabla() {
        // SQL para crear la tabla productos
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS productos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "precio REAL NOT NULL, " +
                "cantidad INTEGER NOT NULL)";
        
        try {
            // Crear un Statement para ejecutar SQL sin parámetros
            Statement statement = conexion.createStatement();
            
            // Ejecutar el SQL
            statement.execute(sqlCrearTabla);
            
            // Cerrar el statement (liberar recursos)
            statement.close();
            
            System.out.println("[BD] ✓ Tabla 'productos' lista");
            
        } catch (SQLException e) {
            System.err.println("[ERROR] No se pudo crear la tabla");
            e.printStackTrace();
        }
    }
    
    /**
     * Devuelve la conexión a la base de datos.
     * 
     * @return la conexión a SQLite
     */
    public Connection obtenerConexion() {
        // Si la conexión fue cerrada, intentamos reconectar
        try {
            if (conexion == null || conexion.isClosed()) {
                inicializarBD();
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] No se pudo verificar la conexión");
            e.printStackTrace();
        }
        return conexion;
    }
    
    /**
     * Cierra la conexión a la base de datos.
     * Debe llamarse al finalizar la aplicación.
     */
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("[BD] Conexión cerrada");
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] No se pudo cerrar la conexión");
            e.printStackTrace();
        }
    }
}
