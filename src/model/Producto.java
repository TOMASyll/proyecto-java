package model;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Single Responsibility (Responsabilidad Única)
 * 
 * Esta clase es responsable SOLO de representar un Producto.
 * No maneja persistencia, validaciones ni lógica de negocio.
 * ============================================================================
 */
public class Producto {
    // Variables de instancia
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    
    /**
     * Constructor sin argumentos (requerido por algunos frameworks).
     */
    public Producto() {
        this.id = 0;
        this.nombre = "";
        this.precio = 0.0;
        this.cantidad = 0;
    }
    
    /**
     * Constructor completo con todos los parámetros.
     * Útil cuando creamos un Producto con datos existentes de la BD.
     * 
     * @param id identificador único del producto
     * @param nombre nombre del producto
     * @param precio precio unitario
     * @param cantidad cantidad en stock
     */
    public Producto(int id, String nombre, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    /**
     * Constructor parcial sin ID (usado al crear productos nuevos).
     * El ID es asignado por la BD (AUTOINCREMENT).
     * 
     * @param nombre nombre del producto
     * @param precio precio unitario
     * @param cantidad cantidad en stock
     */
    public Producto(String nombre, double precio, int cantidad) {
        this.id = 0; // Se asignará en la BD
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    // ==================== GETTERS ====================
    
    /**
     * Obtiene el identificador único del producto.
     * @return el ID del producto
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el nombre del producto.
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Obtiene el precio unitario del producto.
     * @return precio del producto
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Obtiene la cantidad en stock del producto.
     * @return cantidad en stock
     */
    public int getCantidad() {
        return cantidad;
    }
    
    // ==================== SETTERS ====================
    
    /**
     * Establece el identificador único del producto.
     * @param id el nuevo ID
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Establece el nombre del producto.
     * @param nombre el nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Establece el precio unitario del producto.
     * @param precio el nuevo precio
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    /**
     * Establece la cantidad en stock del producto.
     * @param cantidad la nueva cantidad
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    // ==================== toString ====================
    
    /**
     * Devuelve una representación en String del Producto.
     * Útil para imprimirlo y para debugging.
     * 
     * @return representación en String del producto
     */
    @Override
    public String toString() {
        return String.format(
            "Producto{" +
            "id=%d, " +
            "nombre='%s', " +
            "precio=$%.2f, " +
            "cantidad=%d" +
            "}",
            id, nombre, precio, cantidad
        );
    }
    
    /**
     * Método equals para comparar dos productos.
     * Dos productos son iguales si tienen el mismo ID.
     * 
     * @param obj objeto a comparar
     * @return true si los productos tienen el mismo ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Producto otro = (Producto) obj;
        return id == otro.id;
    }
    
    /**
     * Método hashCode consistente con equals().
     * @return código hash del producto
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
