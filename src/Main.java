import java.util.Scanner;
import util.DatabaseConnection;
import repository.ProductoRepository;
import repository.ProductoRepositoryImpl;
import repository.CarreraRepository;
import repository.CarreraRepositoryImpl;
import service.ProductoService;
import service.ProductoServiceImpl;
import service.CarreraService;
import service.CarreraServiceImpl;
import controller.ProductoController;
import simulator.Carrera;
import model.ResultadoCarrera;

/**
 * ============================================================================
 * APLICACIÓN PRINCIPAL - MENÚ DE OPCIONES
 * 
 * RESPONSABILIDADES:
 * 1. Inicializar base de datos y dependencias
 * 2. Mostrar menú principal con opciones
 * 3. Coordinar acceso a módulos:
 *    - Gestión de Productos (CRUD)
 *    - Simulador de Carreras de Caballos
 * 
 * PRINCIPIOS SOLID APLICADOS:
 * - SINGLE RESPONSIBILITY: Main solo coordina, no implementa lógica
 * - DEPENDENCY INVERSION: Inyecta dependencias a Controllers y Services
 * - OPEN/CLOSED: Fácil agregar nuevos módulos sin modificar Main
 * 
 * ARQUITECTURA:
 * Main (punto de entrada y coordinación)
 *   ├→ DatabaseConnection (Singleton)
 *   ├→ ProductoController → ProductoService → ProductoRepository
 *   └→ Carrera → CarreraService → CarreraRepository
 * 
 * ============================================================================
 */
public class Main {
    
    private static Scanner scanner;
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA INTEGRADO DE GESTIÓN              ║");
        System.out.println("║   • Productos                                ║");
        System.out.println("║   • Carreras de Caballos                     ║");
        System.out.println("║                                              ║");
        System.out.println("║   Base de datos: SQLite                      ║");
        System.out.println("║   Arquitectura: SOLID + Threading            ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        scanner = new Scanner(System.in);
        
        try {
            // ===== INICIALIZACIÓN DE DEPENDENCIAS =====
            System.out.println("[MAIN] Inicializando base de datos...");
            DatabaseConnection dbConnection = DatabaseConnection.obtenerInstancia();
            System.out.println("[MAIN] Base de datos lista\n");
            
            // Crear controllers para cada módulo
            System.out.println("[MAIN] Inicializando módulos...");
            
            // Módulo 1: Productos
            ProductoRepository productoRepository = new ProductoRepositoryImpl();
            ProductoService productoService = new ProductoServiceImpl(productoRepository);
            ProductoController productoController = new ProductoController(productoService);
            
            // Módulo 2: Carreras
            CarreraRepository carreraRepository = new CarreraRepositoryImpl();
            CarreraService carreraService = new CarreraServiceImpl(carreraRepository);
            
            System.out.println("[MAIN] Aplicación lista\n");
            
            // ===== BUCLE PRINCIPAL DEL MENÚ =====
            boolean ejecutando = true;
            while (ejecutando) {
                mostrarMenuPrincipal();
                int opcion = obtenerOpcion();
                
                switch (opcion) {
                    case 1:
                        // Abrir módulo de Productos
                        productoController.iniciar();
                        break;
                        
                    case 2:
                        // Iniciar simulador de carreras
                        iniciarSimulador(carreraService);
                        break;
                        
                    case 0:
                        // Salir
                        ejecutando = false;
                        System.out.println("\n[MAIN] Encerrando aplicación...");
                        break;
                        
                    default:
                        System.out.println("\n⚠ Opción no válida. Intenta de nuevo.\n");
                }
            }
            
            // ===== CIERRE DE RECURSOS =====
            System.out.println("[MAIN] Cerrando conexión a base de datos...");
            dbConnection.cerrarConexion();
            System.out.println("[MAIN] ¡Hasta luego!\n");
            
        } catch (Exception e) {
            System.err.println("[ERROR MAIN] Error fatal en la aplicación");
            e.printStackTrace();
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
    
    /**
     * Muestra el menú principal de opciones.
     */
    private static void mostrarMenuPrincipal() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       MENÚ PRINCIPAL                 ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║ 1. Gestión de Productos              ║");
        System.out.println("║ 2. Simulador de Carreras             ║");
        System.out.println("║ 0. Salir                             ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("\nSelecciona una opción: ");
    }
    
    /**
     * Lee y valida la opción del usuario.
     * @return opción válida
     */
    private static int obtenerOpcion() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;  // Opción inválida
        }
    }
    
    /**
     * Inicia el simulador de carreras.
     * 
     * THREADING CONCEPTS USED:
     * - Carrera.iniciarCarrera() crea múltiples threads (uno por caballo)
     * - Cada Caballo extiende Thread y ejecuta su run()
     * - El programa principal (este thread) espera con join()
     * - Luego muestra historial de carreras
     * 
     * @param carreraService servicio de carreras para persistencia
     */
    private static void iniciarSimulador(CarreraService carreraService) {
        System.out.println("\n════════════════════════════════════════════\n");
        
        try {
            // Crear y ejecutar una nueva carrera
            // Carrera maneja internamente la creación de threads
            Carrera carrera = new Carrera(carreraService);
            carrera.iniciarCarrera();
            
            // Mostrar historial de carreras
            mostrarHistorial(carreraService);
            
        } catch (Exception e) {
            System.out.println("[ERROR] Error durante la carrera: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n════════════════════════════════════════════\n");
        pausa();
    }
    
    /**
     * Muestra el historial de carreras guardadas.
     * 
     * @param carreraService servicio para obtener historial
     */
    private static void mostrarHistorial(CarreraService carreraService) {
        try {
            System.out.println("\n╔═══════════════════════════════════════════╗");
            System.out.println("║  📚 HISTORIAL DE CARRERAS GUARDADAS       ║");
            System.out.println("╚═══════════════════════════════════════════╝\n");
            
            java.util.List<ResultadoCarrera> historial = carreraService.obtenerHistorial();
            
            if (historial.isEmpty()) {
                System.out.println("ℹ No hay carreras guardadas aún.\n");
            } else {
                System.out.println(String.format("┌%s┬%s┬%s┬%s┬%s┐",
                    "────┼", "──────────┼", "──────────────────────────┼", "───────┼", "────────────┤"));
                System.out.println(String.format("│ %2s │ %8s │ %-24s │ %5s │ %10s │",
                    "ID", "Ganador", "Fecha", "Tiempo", "Participantes"));
                System.out.println(String.format("├%s┼%s┼%s┼%s┼%s┤",
                    "────┼", "──────────┼", "──────────────────────────┼", "───────┼", "────────────┤"));
                
                for (ResultadoCarrera r : historial) {
                    String tiempoSegundos = String.format("%.1fs", r.getDuracionMs() / 1000.0);
                    String participantesCorto = r.getParticipantes().length() > 10 ?
                        r.getParticipantes().substring(0, 10) + "..." :
                        r.getParticipantes();
                    
                    System.out.println(String.format("│ %2d │ %-8s │ %-24s │ %5s │ %-10s │",
                        r.getId(),
                        r.getGanador(),
                        r.getFecha(),
                        tiempoSegundos,
                        participantesCorto
                    ));
                }
                
                System.out.println(String.format("└%s┴%s┴%s┴%s┴%s┘",
                    "────┴", "──────────┴", "──────────────────────────┴", "───────┴", "────────────┘"));
            }
            
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudo obtener historial: " + e.getMessage());
        }
    }
    
    /**
     * Pausa la ejecución esperando que el usuario presione Enter.
     */
    private static void pausa() {
        System.out.print("\nPresiona ENTER para volver al menú principal...");
        scanner.nextLine();
    }
}
