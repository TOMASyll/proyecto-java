package repository;

import model.Producto;
import util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Open/Closed (Abierto para Extensión, Cerrado para Modificación)
 * y Dependency Inversion (Inyección de Dependencias)
 * 
 * Esta clase implementa la interfaz ProductoRepository.
 * Encapsula toda la lógica de JDBC y SQL.
 * Puede ser reemplazada por otra implementación (BD diferente, API, etc.)
 * sin cambiar el código cliente.
 * ============================================================================
 */
public class ProductoRepositoryImpl implements ProductoRepository {
    
    // Obtenemos la conexión desde DatabaseConnection (Singleton)
    private Connection conexion;
    
    /**
     * Constructor que obtiene la conexión única a la BD.
     */
    public ProductoRepositoryImpl() {
        this.conexion = DatabaseConnection.obtenerInstancia().obtenerConexion();
    }
    
    /**
     * Guarda un nuevo producto en la BD.
     * Usa PreparedStatement para evitar inyección SQL.
     * 
     * @param producto el producto a guardar
     * @return el producto con ID asignado por la BD
     */
    @Override
    public Producto save(Producto producto) {
        // SQL con placeholders (?) para valores parametrizados
        String sql = "INSERT INTO productos (nombre, precio, cantidad) VALUES (?, ?, ?)";
        
        try {
            // PreparedStatement es más seguro que Statement
            // Previene inyección SQL
            PreparedStatement pstmt = conexion.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS // Devuelve el ID generado
            );
            
            // Establecemos los valores en los placeholders
            // Índices comienzan en 1, no en 0
            pstmt.setString(1, producto.getNombre());  // ? #1
            pstmt.setDouble(2, producto.getPrecio());   // ? #2
            pstmt.setInt(3, producto.getCantidad());    // ? #3
            
            // Ejecutamos la inserción
            int filasInsertadas = pstmt.executeUpdate();
            
            if (filasInsertadas > 0) {
                // Obtenemos el ID generado automáticamente
                ResultSet rsIds = pstmt.getGeneratedKeys();
                if (rsIds.next()) {
                    // Asignamos el ID al producto
                    producto.setId(rsIds.getInt(1));
                    System.out.println("[REPO] ✓ Producto guardado con ID: " + producto.getId());
                }
                rsIds.close();
            }
            
            // Cerramos el statement (liberar recursos)
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("[ERROR REPO] No se pudo guardar el producto");
            e.printStackTrace();
        }
        
        return producto;
    }
    
    /**
     * Busca un producto por su ID.
     * 
     * @param id el ID a buscar
     * @return el producto encontrado, o null
     */
    @Override
    public Producto findById(int id) {
        String sql = "SELECT * FROM productos WHERE id = ?";
        Producto producto = null;
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, id);  // Valor del placeholder
            
            // executeQuery() devuelve un ResultSet
            ResultSet rs = pstmt.executeQuery();
            
            // Si hay un resultado
            if (rs.next()) {
                // Extraemos los datos del ResultSet
                producto = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("cantidad")
                );
                System.out.println("[REPO] ✓ Producto encontrado: ID " + id);
            } else {
                System.out.println("[REPO] ℹ No se encontró producto con ID: " + id);
            }
            
            rs.close();
            pstmt.close();
            
        } catch (SQLException e) {
            System.err.println("[ERROR REPO] No se pudo buscar el producto");
            e.printStackTrace();
        }
        
        return producto;
    }
    
    /**
     * Obtiene todos los productos de la BD.
     * 
     * @return lista de productos
     */
    @Override
    public List<Producto> findAll() {
        String sql = "SELECT * FROM productos";
        List<Producto> productos = new ArrayList<>();
        
        try {
            // Statement para consultas sin parámetros
            Statement stmt = conexion.createStatement();
            
            ResultSet rs = stmt.executeQuery(sql);
            
            // Iteramos sobre todos los resultados
            while (rs.next()) {
                // Creamos un Producto con cada fila
                Producto producto = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("cantidad")
                );
                productos.add(producto);
            }
            
            System.out.println("[REPO] ✓ Se obtuvieron " + productos.size() + " productos");
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("[ERROR REPO] No se pudieron obtener los productos");
            e.printStackTrace();
        }
        
        return productos;
    }
    
    /**
     * Actualiza un producto existente.
     * 
     * @param producto el producto con datos actualizados
     * @return true si se actualizó, false en otro caso
     */
    @Override
    public boolean update(Producto producto) {
        String sql = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ? WHERE id = ?";
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setString(1, producto.getNombre());
            pstmt.setDouble(2, producto.getPrecio());
            pstmt.setInt(3, producto.getCantidad());
            pstmt.setInt(4, producto.getId());  // Condición WHERE
            
            // executeUpdate() devuelve el número de filas afectadas
            int filasActualizadas = pstmt.executeUpdate();
            
            if (filasActualizadas > 0) {
                System.out.println("[REPO] ✓ Producto actualizado: ID " + producto.getId());
                pstmt.close();
                return true;
            } else {
                System.out.println("[REPO] ℹ No se encontró producto para actualizar: ID " + producto.getId());
                pstmt.close();
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("[ERROR REPO] No se pudo actualizar el producto");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Elimina un producto por ID.
     * 
     * @param id el ID del producto a eliminar
     * @return true si se eliminó, false en otro caso
     */
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";
        
        try {
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            // Ejecutamos el DELETE
            int filasEliminadas = pstmt.executeUpdate();
            
            if (filasEliminadas > 0) {
                System.out.println("[REPO] ✓ Producto eliminado: ID " + id);
                pstmt.close();
                return true;
            } else {
                System.out.println("[REPO] ℹ No se encontró producto para eliminar: ID " + id);
                pstmt.close();
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("[ERROR REPO] No se pudo eliminar el producto");
            e.printStackTrace();
            return false;
        }
    }
}
