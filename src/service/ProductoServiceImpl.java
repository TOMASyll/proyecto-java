package service;

import model.Producto;
import repository.ProductoRepository;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Single Responsibility (Responsabilidad Única)
 * y Dependency Inversion (Inyección de Dependencias)
 * 
 * Esta clase es responsable de la lógica de negocio y validaciones.
 * Depende de la interfaz ProductoRepository, no de su implementación.
 * La dependencia se inyecta por constructor.
 * ============================================================================
 */
public class ProductoServiceImpl implements ProductoService {
    
    // Referencia a la interfaz (no a la implementación concreta)
    private ProductoRepository repository;
    
    /**
     * Constructor que recibe la dependencia (inyección de dependencias).
     * El servicio no crea el repository, se le proporciona desde fuera.
     * 
     * @param repository implementación de ProductoRepository
     */
    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }
    
    /**
     * Guarda un nuevo producto después de validar los datos.
     * 
     * Validaciones:
     * - Nombre no puede estar vacío
     * - Precio debe ser mayor a 0
     * - Cantidad debe ser >= 0
     * 
     * @param producto el producto a guardar
     * @return el producto guardado con ID asignado
     * @throws IllegalArgumentException si la validación falla
     */
    @Override
    public Producto save(Producto producto) {
        // Validar nombre
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("❌ El nombre del producto no puede estar vacío");
        }
        
        // Validar precio
        if (producto.getPrecio() <= 0) {
            throw new IllegalArgumentException("❌ El precio debe ser mayor a 0");
        }
        
        // Validar cantidad
        if (producto.getCantidad() < 0) {
            throw new IllegalArgumentException("❌ La cantidad no puede ser negativa");
        }
        
        // Si todas las validaciones pasan, guardamos en el repository
        return repository.save(producto);
    }
    
    /**
     * Busca un producto por ID.
     * 
     * @param id el ID a buscar
     * @return el producto, o null si no existe
     */
    @Override
    public Producto findById(int id) {
        // Validar que el ID sea válido
        if (id <= 0) {
            System.out.println("❌ El ID debe ser mayor a 0");
            return null;
        }
        
        return repository.findById(id);
    }
    
    /**
     * Obtiene todos los productos.
     * 
     * @return lista de productos
     */
    @Override
    public List<Producto> findAll() {
        return repository.findAll();
    }
    
    /**
     * Actualiza un producto después de validar los datos.
     * 
     * @param producto el producto con datos actualizados
     * @return true si se actualizó, false si no existe
     * @throws IllegalArgumentException si la validación falla
     */
    @Override
    public boolean update(Producto producto) {
        // Validar ID
        if (producto.getId() <= 0) {
            throw new IllegalArgumentException("❌ El ID debe ser válido");
        }
        
        // Validar nombre
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("❌ El nombre no puede estar vacío");
        }
        
        // Validar precio
        if (producto.getPrecio() <= 0) {
            throw new IllegalArgumentException("❌ El precio debe ser mayor a 0");
        }
        
        // Validar cantidad
        if (producto.getCantidad() < 0) {
            throw new IllegalArgumentException("❌ La cantidad no puede ser negativa");
        }
        
        // Si todas las validaciones pasan, actualizamos
        return repository.update(producto);
    }
    
    /**
     * Elimina un producto.
     * 
     * @param id el ID del producto a eliminar
     * @return true si se eliminó, false si no existe
     */
    @Override
    public boolean delete(int id) {
        // Validar ID
        if (id <= 0) {
            System.out.println("❌ El ID debe ser mayor a 0");
            return false;
        }
        
        return repository.delete(id);
    }
    
    /**
     * Busca productos por nombre (búsqueda parcial, case-insensitive).
     * 
     * @param nombre texto a buscar
     * @return lista de productos coincidentes
     */
    @Override
    public List<Producto> findByNombre(String nombre) {
        // Validar entrada
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("❌ Ingrese un nombre para buscar");
            return java.util.Collections.emptyList();
        }
        
        // Obtener todos los productos
        List<Producto> todos = repository.findAll();
        
        // Filtrar usando Stream API
        // Convertimos a minúsculas para búsqueda case-insensitive
        String nombreBusqueda = nombre.toLowerCase().trim();
        
        List<Producto> resultados = todos.stream()
            .filter(p -> p.getNombre().toLowerCase().contains(nombreBusqueda))
            .collect(Collectors.toList());
        
        if (resultados.isEmpty()) {
            System.out.println("[SERVICIO] ℹ No se encontraron productos con nombre: " + nombre);
        } else {
            System.out.println("[SERVICIO] ✓ Se encontraron " + resultados.size() + 
                             " producto(s)");
        }
        
        return resultados;
    }
}
