package service;

import model.Producto;
import java.util.List;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Interface Segregation (Segregación de Interfaces)
 * y Dependency Inversion (Inversión de Dependencias)
 * 
 * Esta interfaz define los métodos de lógica de negocio.
 * El servicio actúa como intermediario entre Controller y Repository.
 * Encapsula validaciones y reglas de negocio.
 * ============================================================================
 */
public interface ProductoService {
    /**
     * Guarda un nuevo producto validando datos.
     * 
     * @param producto el producto a guardar
     * @return el producto guardado
     * @throws IllegalArgumentException si los datos no son válidos
     */
    Producto save(Producto producto);
    
    /**
     * Busca un producto por su ID.
     * 
     * @param id el ID del producto
     * @return el producto encontrado, o null
     */
    Producto findById(int id);
    
    /**
     * Obtiene todos los productos.
     * 
     * @return lista de todos los productos
     */
    List<Producto> findAll();
    
    /**
     * Actualiza un producto validando datos.
     * 
     * @param producto el producto con datos actualizados
     * @return true si se actualizó, false si no existe
     * @throws IllegalArgumentException si los datos no son válidos
     */
    boolean update(Producto producto);
    
    /**
     * Elimina un producto.
     * 
     * @param id el ID del producto
     * @return true si se eliminó, false si no existe
     */
    boolean delete(int id);
    
    /**
     * Busca productos por nombre (búsqueda parcial).
     * 
     * @param nombre texto a buscar en el nombre
     * @return lista de productos que coinciden
     */
    List<Producto> findByNombre(String nombre);
}
