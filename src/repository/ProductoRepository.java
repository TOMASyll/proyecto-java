package repository;

import model.Producto;
import java.util.List;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Interface Segregation (Segregación de Interfaces)
 * y Dependency Inversion (Inversión de Dependencias)
 * 
 * Esta interfaz define SOLO los métodos necesarios para persistencia.
 * Las clases dependen de la INTERFAZ, no de la implementación concreta.
 * ============================================================================
 */
public interface ProductoRepository {
    /**
     * Guarda un nuevo producto en la base de datos.
     * 
     * @param producto el producto a guardar
     * @return el producto guardado (con ID asignado)
     */
    Producto save(Producto producto);
    
    /**
     * Busca un producto por su ID.
     * 
     * @param id el ID del producto
     * @return el producto encontrado, o null si no existe
     */
    Producto findById(int id);
    
    /**
     * Obtiene todos los productos de la base de datos.
     * 
     * @return lista de todos los productos
     */
    List<Producto> findAll();
    
    /**
     * Actualiza un producto existente en la base de datos.
     * 
     * @param producto el producto con datos actualizados
     * @return true si se actualizó, false si no existe
     */
    boolean update(Producto producto);
    
    /**
     * Elimina un producto de la base de datos.
     * 
     * @param id el ID del producto a eliminar
     * @return true si se eliminó, false si no existe
     */
    boolean delete(int id);
}
