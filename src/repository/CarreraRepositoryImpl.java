package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ResultadoCarrera;
import util.DatabaseConnection;

/**
 * ============================================================================
 * CLASE CarreraRepositoryImpl - Implementación de Persistencia
 * 
 * RESPONSABILIDADES:
 * 1. Gestionar conexión a base de datos (usa DatabaseConnection singleton)
 * 2. Crear tabla si no existe
 * 3. Insertar registros de carreras
 * 4. Recuperar historial completo
 * 
 * PATTERN: Singleton + Repository Pattern
 * DatabaseConnection es singleton: garantiza una sola conexión
 * 
 * SEGURIDAD: Usa PreparedStatement para evitar SQL Injection
 * 
 * CONEXIÓN PERSISTENTE: La conexión se obtiene del Singleton y se mantiene
 * abierta durante todo el ciclo de vida de la aplicación. Solo se cierran
 * PreparedStatement y ResultSet en cada operación.
 * ============================================================================
 */
public class CarreraRepositoryImpl implements CarreraRepository {
    
    // Conexión persistente obtenida del Singleton
    private Connection conexion;
    
    /**
     * Constructor que obtiene la conexión única del Singleton e inicializa la tabla.
     * Se ejecuta una sola vez al crear la instancia.
     */
    public CarreraRepositoryImpl() {
        this.conexion = DatabaseConnection.obtenerInstancia().obtenerConexion();
        crearTabla();
    }
    
    /**
     * Crea la tabla de carreras si no existe.
     * 
     * ESTRUCTURA:
     * - id: clave primaria auto-incrementada
     * - ganador: nombre del caballo ganador
     * - fecha: timestamp de la carrera
     * - duracion_ms: duración en milisegundos
     * - participantes: lista de caballos separados por comas
     */
    private void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS carreras (" +
                     "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "  ganador TEXT NOT NULL," +
                     "  fecha TEXT NOT NULL," +
                     "  duracion_ms INTEGER NOT NULL," +
                     "  participantes TEXT NOT NULL" +
                     ")";
        
        Statement stmt = null;
        try {
            stmt = conexion.createStatement();
            stmt.execute(sql);
            System.out.println("[DB] Tabla 'carreras' lista.");
            
        } catch (SQLException e) {
            System.out.println("[ERROR] No se pudo crear tabla carreras: " + e.getMessage());
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    System.err.println("[ERROR] No se pudo cerrar Statement: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Guarda un resultado de carrera en la base de datos.
     * 
     * SEGURIDAD: Usa PreparedStatement para evitar SQL Injection
     * Los ? son reemplazados de forma segura con los valores reales.
     * 
     * CICLO DE VIDA: La Connection se mantiene abierta. Solo cierra PreparedStatement.
     * 
     * @param resultado objeto ResultadoCarrera a guardar
     * @throws Exception si hay error SQL
     */
    @Override
    public void guardar(ResultadoCarrera resultado) throws Exception {
        String sql = "INSERT INTO carreras (ganador, fecha, duracion_ms, participantes) " +
                     "VALUES (?, ?, ?, ?)";
        
        PreparedStatement pstmt = null;
        try {
            pstmt = conexion.prepareStatement(sql);
            
            pstmt.setString(1, resultado.getGanador());
            pstmt.setString(2, resultado.getFecha());
            pstmt.setLong(3, resultado.getDuracionMs());
            pstmt.setString(4, resultado.getParticipantes());
            
            int filasAfectadas = pstmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("[DB] Carrera guardada correctamente.");
            }
            
        } catch (SQLException e) {
            System.out.println("[ERROR] No se pudo guardar carrera: " + e.getMessage());
            throw e;
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    System.err.println("[ERROR] No se pudo cerrar PreparedStatement: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Obtiene el historial completo de carreras guardadas.
     * 
     * CICLO DE VIDA: La Connection se mantiene abierta. Solo cierra PreparedStatement y ResultSet.
     * 
     * @return lista de ResultadoCarrera ordenada por fecha descendente
     * @throws Exception si hay error SQL
     */
    @Override
    public List<ResultadoCarrera> obtenerHistorial() throws Exception {
        List<ResultadoCarrera> historial = new ArrayList<>();
        
        String sql = "SELECT id, ganador, fecha, duracion_ms, participantes " +
                     "FROM carreras " +
                     "ORDER BY fecha DESC";
        
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = conexion.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                ResultadoCarrera resultado = new ResultadoCarrera(
                    rs.getInt("id"),
                    rs.getString("ganador"),
                    rs.getString("fecha"),
                    rs.getLong("duracion_ms"),
                    rs.getString("participantes")
                );
                historial.add(resultado);
            }
            
        } catch (SQLException e) {
            System.out.println("[ERROR] No se pudo obtener historial: " + e.getMessage());
            throw e;
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    System.err.println("[ERROR] No se pudo cerrar ResultSet: " + e.getMessage());
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    System.err.println("[ERROR] No se pudo cerrar PreparedStatement: " + e.getMessage());
                }
            }
        }
        
        return historial;
    }
}
