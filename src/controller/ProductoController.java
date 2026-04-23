package controller;

import model.Producto;
import service.ProductoService;
import java.util.List;
import java.util.Scanner;

/**
 * ============================================================================
 * PRINCIPIO SOLID: Single Responsibility (Responsabilidad Única)
 * 
 * Esta clase es responsable SOLO de la presentación e interacción con usuario.
 * No contiene lógica de negocio (eso está en ProductoService).
 * Recibe las dependencias inyectadas.
 * ============================================================================
 */
public class ProductoController {
    
    // Servicio inyectado
    private ProductoService service;
    
    // Scanner para leer entrada del usuario
    private Scanner scanner;
    
    /**
     * Constructor que recibe el servicio inyectado.
     * 
     * @param service servicio de productos
     */
    public ProductoController(ProductoService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Inicia el menú principal de la aplicación.
     * Continúa hasta que el usuario selecciona "Salir" (opción 0).
     */
    public void iniciar() {
        int opcion;
        
        do {
            mostrarMenu();
            opcion = leerOpcion();
            
            // Switch con las opciones del menú
            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    verTodos();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    actualizarProducto();
                    break;
                case 5:
                    eliminarProducto();
                    break;
                case 6:
                    buscarPorNombre();
                    break;
                case 0:
                    System.out.println("\n✓ ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intente de nuevo.\n");
            }
            
        } while (opcion != 0);
        
        // Cerrar scanner
        scanner.close();
    }
    
    /**
     * Muestra el menú principal con box-drawing characters.
     */
    private void mostrarMenu() {
        System.out.println("\n╔════════════════════════════╗");
        System.out.println("║  GESTIÓN DE PRODUCTOS      ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║ 1. Agregar producto        ║");
        System.out.println("║ 2. Ver todos               ║");
        System.out.println("║ 3. Buscar por ID           ║");
        System.out.println("║ 4. Actualizar producto     ║");
        System.out.println("║ 5. Eliminar producto       ║");
        System.out.println("║ 6. Buscar por nombre       ║");
        System.out.println("║ 0. Salir                   ║");
        System.out.println("╚════════════════════════════╝");
        System.out.print("Seleccione opción: ");
    }
    
    /**
     * Lee la opción del usuario desde entrada estándar.
     * Maneja excepciones si la entrada no es un número.
     * 
     * @return la opción ingresada
     */
    private int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }
    
    /**
     * Opción 1: Agregar un nuevo producto.
     * Solicita datos al usuario y valida antes de guardar.
     */
    private void agregarProducto() {
        System.out.println("\n─── AGREGAR PRODUCTO ───");
        
        try {
            // Solicitar nombre
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine().trim();
            
            // Solicitar precio
            System.out.print("Precio ($): ");
            double precio = Double.parseDouble(scanner.nextLine().trim());
            
            // Solicitar cantidad
            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(scanner.nextLine().trim());
            
            // Crear el producto
            Producto producto = new Producto(nombre, precio, cantidad);
            
            // Guardar a través del servicio (validaciones incluidas)
            Producto guardado = service.save(producto);
            
            System.out.println("✓ Producto agregado exitosamente (ID: " + guardado.getId() + ")\n");
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Ingrese números válidos para precio y cantidad\n");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage() + "\n");
        }
    }
    
    /**
     * Opción 2: Ver todos los productos.
     */
    private void verTodos() {
        System.out.println("\n─── TODOS LOS PRODUCTOS ───");
        
        List<Producto> productos = service.findAll();
        
        if (productos.isEmpty()) {
            System.out.println("ℹ No hay productos registrados.\n");
        } else {
            System.out.println(String.format("┌%s┬%s┬%s┬%s┐",
                "─────┼─", "────────────────────┼─", "─────────┼─", "─────"));
            System.out.println(String.format("│ %3s │ %-18s │ $%7s │ %5s │",
                "ID", "Nombre", "Precio", "Cantidad"));
            System.out.println(String.format("├%s┼%s┼%s┼%s┤",
                "─────┼─", "────────────────────┼─", "─────────┼─", "─────"));
            
            // Mostrar cada producto en formato tabular
            for (Producto p : productos) {
                System.out.println(String.format("│ %3d │ %-18s │ $%7.2f │ %5d │",
                    p.getId(), p.getNombre(), p.getPrecio(), p.getCantidad()));
            }
            
            System.out.println(String.format("└%s┴%s┴%s┴%s┘\n",
                "─────┴─", "────────────────────┴─", "─────────┴─", "─────"));
        }
    }
    
    /**
     * Opción 3: Buscar un producto por su ID.
     */
    private void buscarPorId() {
        System.out.println("\n─── BUSCAR POR ID ───");
        
        try {
            System.out.print("Ingrese el ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Producto producto = service.findById(id);
            
            if (producto == null) {
                System.out.println("❌ No se encontró producto con ID: " + id + "\n");
            } else {
                mostrarProductoDetallado(producto);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Ingrese un ID válido (número)\n");
        }
    }
    
    /**
     * Opción 4: Actualizar un producto existente.
     */
    private void actualizarProducto() {
        System.out.println("\n─── ACTUALIZAR PRODUCTO ───");
        
        try {
            // Buscar el producto existente
            System.out.print("Ingrese el ID del producto a actualizar: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Producto producto = service.findById(id);
            
            if (producto == null) {
                System.out.println("❌ No se encontró producto con ID: " + id + "\n");
                return;
            }
            
            // Mostrar datos actuales
            System.out.println("\nDatos actuales:");
            mostrarProductoDetallado(producto);
            
            // Solicitar nuevos datos
            System.out.println("\nIngrese los nuevos datos (o presione Enter para mantener):");
            
            System.out.print("Nombre [" + producto.getNombre() + "]: ");
            String nombre = scanner.nextLine().trim();
            if (!nombre.isEmpty()) {
                producto.setNombre(nombre);
            }
            
            System.out.print("Precio [$" + producto.getPrecio() + "]: ");
            String precioStr = scanner.nextLine().trim();
            if (!precioStr.isEmpty()) {
                producto.setPrecio(Double.parseDouble(precioStr));
            }
            
            System.out.print("Cantidad [" + producto.getCantidad() + "]: ");
            String cantidadStr = scanner.nextLine().trim();
            if (!cantidadStr.isEmpty()) {
                producto.setCantidad(Integer.parseInt(cantidadStr));
            }
            
            // Actualizar a través del servicio (con validaciones)
            if (service.update(producto)) {
                System.out.println("✓ Producto actualizado exitosamente\n");
            } else {
                System.out.println("❌ No se pudo actualizar el producto\n");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Ingrese datos válidos\n");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage() + "\n");
        }
    }
    
    /**
     * Opción 5: Eliminar un producto.
     */
    private void eliminarProducto() {
        System.out.println("\n─── ELIMINAR PRODUCTO ───");
        
        try {
            System.out.print("Ingrese el ID del producto a eliminar: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            // Mostrar el producto antes de eliminar
            Producto producto = service.findById(id);
            
            if (producto == null) {
                System.out.println("❌ No se encontró producto con ID: " + id + "\n");
                return;
            }
            
            // Confirmación
            System.out.println("\nProducto a eliminar:");
            mostrarProductoDetallado(producto);
            
            System.out.print("\n¿Confirma la eliminación? (s/n): ");
            String confirmacion = scanner.nextLine().trim().toLowerCase();
            
            if (confirmacion.equals("s")) {
                if (service.delete(id)) {
                    System.out.println("✓ Producto eliminado exitosamente\n");
                } else {
                    System.out.println("❌ No se pudo eliminar el producto\n");
                }
            } else {
                System.out.println("ℹ Eliminación cancelada\n");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Ingrese un ID válido\n");
        }
    }
    
    /**
     * Opción 6: Buscar productos por nombre.
     */
    private void buscarPorNombre() {
        System.out.println("\n─── BUSCAR POR NOMBRE ───");
        
        System.out.print("Ingrese el nombre (o parte de él): ");
        String nombre = scanner.nextLine().trim();
        
        List<Producto> resultados = service.findByNombre(nombre);
        
        if (resultados.isEmpty()) {
            System.out.println("ℹ No se encontraron productos\n");
        } else {
            System.out.println("\nResultados de búsqueda:");
            System.out.println(String.format("┌%s┬%s┬%s┬%s┐",
                "─────┼─", "────────────────────┼─", "─────────┼─", "─────"));
            System.out.println(String.format("│ %3s │ %-18s │ $%7.2f │ %5d │",
                "ID", "Nombre", "Precio", "Cantidad"));
            System.out.println(String.format("├%s┼%s┼%s┼%s┤",
                "─────┼─", "────────────────────┼─", "─────────┼─", "─────"));
            
            for (Producto p : resultados) {
                System.out.println(String.format("│ %3d │ %-18s │ $%7.2f │ %5d │",
                    p.getId(), p.getNombre(), p.getPrecio(), p.getCantidad()));
            }
            
            System.out.println(String.format("└%s┴%s┴%s┴%s┘\n",
                "─────┴─", "────────────────────┴─", "─────────┴─", "─────"));
        }
    }
    
    /**
     * Muestra los detalles de un producto de forma legible.
     * 
     * @param producto el producto a mostrar
     */
    private void mostrarProductoDetallado(Producto producto) {
        System.out.println("┌────────────────────────────────┐");
        System.out.println(String.format("│ ID:       %3d                   │", producto.getId()));
        System.out.println(String.format("│ Nombre:   %-20s    │", producto.getNombre()));
        System.out.println(String.format("│ Precio:   $%-20.2f  │", producto.getPrecio()));
        System.out.println(String.format("│ Cantidad: %-20d    │", producto.getCantidad()));
        System.out.println("└────────────────────────────────┘");
    }
}
