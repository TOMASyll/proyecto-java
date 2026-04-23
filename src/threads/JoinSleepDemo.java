package threads;

/**
 * ============================================================================
 * EJERCICIO 5: JoinSleepDemo - join() y sleep()
 * ============================================================================
 * 
 * CONCEPTO:
 * - sleep(): Pausa el thread actual durante un tiempo especificado
 * - join(): Hace que el thread actual espere a que otro thread termine
 * 
 * Ambos métodos son fundamentales para controlar el flujo de threads.
 * 
 * ¿POR QUÉ ES ÚTIL?
 * - sleep(): Controlar ritmo de ejecución, crear demoras simuladas
 * - join(): Esperar a que tareas prerequisito terminen antes de continuar
 * - Permite coordinación entre threads (no es la mejor forma, pero útil)
 * 
 * SALIDA ESPERADA:
 * 1. Main crea e inicia 3 threads (Tarea A, B, C)
 * 2. Cada thread ejecuta con su propio ritmo usando sleep()
 * 3. Main espera a que todos terminen usando join()
 * 4. Solo después que todos terminan, main continúa
 * 
 * ============================================================================
 */
public class JoinSleepDemo {
    
    /**
     * Clase que representa una tarea que se ejecuta con demoras.
     * La demora simula un trabajo real.
     */
    public static class TareaConDemora extends Thread {
        private int duracionSegundos;
        
        // Constructor
        public TareaConDemora(String nombre, int duracionSegundos) {
            // Establecemos el nombre del thread
            super(nombre);
            this.duracionSegundos = duracionSegundos;
        }
        
        /**
         * Método run que ejecuta la tarea con demoras.
         */
        @Override
        public void run() {
            System.out.println("[" + getName() + "] INICIÓ - ejecutará durante " + 
                             duracionSegundos + " segundos");
            
            // Ejecutamos la tarea en pasos
            for (int paso = 1; paso <= duracionSegundos; paso++) {
                // Imprimimos el progreso
                System.out.println("[" + getName() + "] Paso " + paso + "/" + 
                                 duracionSegundos);
                
                try {
                    // sleep() pausa este thread específico por 1 segundo (1000 ms)
                    // Los otros threads continúan ejecutándose (no están pausados)
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // Si otro thread interrumpe este durante sleep
                    System.out.println("[" + getName() + "] Fue interrumpido");
                    // Restauramos el estado de interrupción (buena práctica)
                    Thread.currentThread().interrupt();
                    // Salimos del método run (y el thread termina)
                    return;
                }
            }
            
            // Imprimimos cuando la tarea termina
            System.out.println("[" + getName() + "] TERMINÓ ✓");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 5: JOIN Y SLEEP ===\n");
        
        // Imprimimos el thread actual (main)
        System.out.println("[" + Thread.currentThread().getName() + "] INICIANDO MAIN\n");
        
        // Creamos 3 threads con diferentes duraciones
        TareaConDemora tarea1 = new TareaConDemora("Tarea-A", 3);
        TareaConDemora tarea2 = new TareaConDemora("Tarea-B", 5);
        TareaConDemora tarea3 = new TareaConDemora("Tarea-C", 2);
        
        // Iniciamos los 3 threads
        // Aunque se inician en orden, se ejecutan concurrentemente
        System.out.println("Iniciando los 3 threads...\n");
        tarea1.start();
        tarea2.start();
        tarea3.start();
        
        System.out.println("[" + Thread.currentThread().getName() + 
                         "] Threads iniciados, esperando a que terminen...\n");
        
        try {
            // AQUÍ ES LO IMPORTANTE: Usamos join() para esperar a que cada thread termine
            
            // join() pausa el thread main hasta que tarea1 termine
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Esperando a Tarea-A...");
            tarea1.join();
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Tarea-A completada\n");
            
            // join() pausa el thread main hasta que tarea2 termine
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Esperando a Tarea-B...");
            tarea2.join();
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Tarea-B completada\n");
            
            // join() pausa el thread main hasta que tarea3 termine
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Esperando a Tarea-C...");
            tarea3.join();
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Tarea-C completada\n");
            
        } catch (InterruptedException e) {
            // Si el thread main es interrumpido durante algún join()
            System.out.println("[" + Thread.currentThread().getName() + 
                             "] Fue interrumpido durante espera");
        }
        
        // Después de esto, sabemos que TODOS los threads terminaron
        System.out.println("[" + Thread.currentThread().getName() + 
                         "] TODOS LOS THREADS COMPLETARON");
        System.out.println("[" + Thread.currentThread().getName() + 
                         "] FINALIZANDO MAIN\n");
    }
}
