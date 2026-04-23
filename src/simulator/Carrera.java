package simulator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.ResultadoCarrera;
import service.CarreraService;

/**
 * ============================================================================
 * CLASE Carrera - Orquestador de la Carrera
 * 
 * CONCEPTO DE THREADING:
 * - Crea múltiples threads (uno por Caballo)
 * - Usa Thread.start() para lanzar ejecución concurrente
 * - Usa Thread.join() para esperar a que todos terminen
 * - El thread principal (main) coordina y visualiza el progreso
 * 
 * WHY JOIN() IS ESSENTIAL:
 * Sin join(), el programa continuaría inmediatamente después de start()
 * sin esperar a que los caballos terminen. join() bloquea el thread
 * principal hasta que cada thread hijo complete su ejecución.
 * Esto es CRÍTICO para guardar resultados correctos en BD.
 * 
 * FLUJO:
 * 1. Crear 5 caballos con nombres y emojis
 * 2. Registrar tiempo inicial con System.currentTimeMillis()
 * 3. Iniciar todos los threads con start()
 * 4. Loop: mostrar pista cada 200ms, detectar ganador
 * 5. join() espera a todos los caballos
 * 6. Calcular duración total
 * 7. Mostrar podio final
 * 8. Guardar en BD via CarreraService
 * ============================================================================
 */
public class Carrera {
    private List<Caballo> caballos;
    private Caballo ganador;
    private CarreraService service;
    
    /**
     * Constructor que inyecta el servicio.
     * Inyección de dependencia: permite desacoplamiento y testing.
     * 
     * @param service servicio de persistencia
     */
    public Carrera(CarreraService service) {
        this.caballos = new ArrayList<>();
        this.ganador = null;
        this.service = service;
        
        // Crear los 5 caballos con nombres y emojis
        caballos.add(new Caballo("Rayo", "⚡"));
        caballos.add(new Caballo("Trueno", "🌩"));
        caballos.add(new Caballo("Viento", "💨"));
        caballos.add(new Caballo("Fuego", "🔥"));
        caballos.add(new Caballo("Roca", "🪨"));
    }
    
    /**
     * Inicia la carrera: crea threads, monitorea progreso, determina ganador,
     * espera finalización y guarda resultados.
     * 
     * THREADING POINTS:
     * 1. start() - lanza ejecución concurrente de cada thread
     * 2. while loop - monitorea progreso sin bloquear threads
     * 3. join() - ESPERA a que todos completen antes de continuar
     * 4. guardarResultado() - usa datos finales garantizados
     */
    public void iniciarCarrera() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   🏁 INICIANDO CARRERA DE CABALLOS 🏁      ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Registrar tiempo inicial
        long tiempoInicio = System.currentTimeMillis();
        
        try {
            // ===== INICIO DE THREADS =====
            System.out.println("[PREPARACIÓN] Colocando caballos en la línea de salida...\n");
            Thread.sleep(1000);
            
            // Iniciar todos los threads
            for (Caballo caballo : caballos) {
                caballo.start();
            }
            
            System.out.println("\n¡¡¡QUE COMIENCE LA CARRERA!!!\n");
            Thread.sleep(500);
            
            // ===== MONITOREO DE PROGRESO =====
            // Mostrar pista mientras algún caballo no haya terminado
            boolean carreraEnCurso = true;
            while (carreraEnCurso) {
                // Mostrar estado actual
                Pista.mostrarPista(caballos);
                
                // Pequeña pausa antes de siguiente actualización
                Thread.sleep(200);
                
                // Verificar si hay ganador (primer caballo en llegar a 100)
                for (Caballo c : caballos) {
                    if (c.getProgreso() >= 100 && ganador == null) {
                        ganador = c;
                        ganador.setGanador(true);
                    }
                }
                
                // Continuar mientras haya caballos sin terminar
                carreraEnCurso = false;
                for (Caballo c : caballos) {
                    if (c.getProgreso() < 100) {
                        carreraEnCurso = true;
                        break;
                    }
                }
            }
            
        } catch (InterruptedException e) {
            System.out.println("[ERROR] La carrera fue interrumpida: " + e.getMessage());
            return;
        }
        
        // ===== ESPERAR FINALIZACIÓN (CRITICAL) =====
        // join() GARANTIZA que todos los threads terminaron antes de continuar
        // Esto es ESENCIAL para obtener datos consistentes para la BD
        System.out.println("\n⏳ Esperando a que todos los caballos crucen la meta...\n");
        try {
            for (Caballo caballo : caballos) {
                caballo.join();  // Bloquea hasta que este thread termine
            }
        } catch (InterruptedException e) {
            System.out.println("[ERROR] Interrupción durante espera: " + e.getMessage());
        }
        
        // Registrar tiempo final
        long tiempoFin = System.currentTimeMillis();
        long duracionMs = tiempoFin - tiempoInicio;
        
        // ===== MOSTRAR RESULTADO FINAL =====
        mostrarPodio(duracionMs);
        
        // ===== GUARDAR EN BASE DE DATOS =====
        guardarResultado(duracionMs);
    }
    
    /**
     * Muestra el podio final con el ganador y otros caballos.
     * 
     * @param duracionMs duración total de la carrera en milisegundos
     */
    private void mostrarPodio(long duracionMs) {
        Pista.mostrarPista(caballos);
        
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║        🏆 RESULTADOS FINALES 🏆            ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        if (ganador != null) {
            System.out.println(String.format("🥇 GANADOR: %s %s", ganador.getEmoji(), ganador.getNombre()));
            System.out.println(String.format("   Distancia: %d metros", ganador.getProgreso()));
            System.out.println(String.format("   Tiempo: %.2f segundos", duracionMs / 1000.0));
        }
        
        System.out.println("\n📊 Estadísticas de participantes:\n");
        for (int i = 0; i < caballos.size(); i++) {
            Caballo c = caballos.get(i);
            System.out.println(String.format("   %d. %s %s - Progreso: %d", 
                i + 1, c.getEmoji(), c.getNombre(), c.getProgreso()));
        }
        
        System.out.println("\n" + "═".repeat(50) + "\n");
    }
    
    /**
     * Guarda el resultado de la carrera en la base de datos.
     * 
     * IMPORTANTE:
     * Este método se ejecuta DESPUÉS de join(), garantizando que:
     * - Todos los threads han terminado
     * - El ganador está definido
     * - Los datos son consistentes
     * 
     * @param duracionMs duración de la carrera
     */
    private void guardarResultado(long duracionMs) {
        try {
            String nombreGanador = ganador != null ? ganador.getNombre() : "Desconocido";
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            // Obtener lista de participantes
            StringBuilder participantes = new StringBuilder();
            for (int i = 0; i < caballos.size(); i++) {
                if (i > 0) participantes.append(", ");
                participantes.append(caballos.get(i).getNombre());
            }
            
            // Crear objeto resultado
            ResultadoCarrera resultado = new ResultadoCarrera(
                nombreGanador,
                fecha,
                duracionMs,
                participantes.toString()
            );
            
            // Guardar en BD
            service.guardarResultado(resultado);
            System.out.println("✓ Resultado guardado en base de datos.");
            
        } catch (Exception e) {
            System.out.println("[ERROR] No se pudo guardar el resultado: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Obtiene el ganador de la carrera.
     * @return caballo ganador
     */
    public Caballo getGanador() {
        return ganador;
    }
    
    /**
     * Obtiene la lista de caballos.
     * @return lista de caballos participantes
     */
    public List<Caballo> getCaballos() {
        return caballos;
    }
}
