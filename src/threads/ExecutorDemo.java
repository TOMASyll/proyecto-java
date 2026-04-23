package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * ============================================================================
 * EJERCICIO 4: ExecutorDemo - ExecutorService para gestionar Threads
 * ============================================================================
 * 
 * CONCEPTO:
 * ExecutorService es un pool de threads administrado que reutiliza threads
 * existentes para ejecutar múltiples tareas. Es más eficiente que crear
 * nuevos threads continuamente.
 * 
 * ¿POR QUÉ ES ÚTIL?
 * - Gestión automática de threads (no tenemos que crear cada uno)
 * - Reutilización de threads (reduce overhead de creación)
 * - Límite controlable de threads concurrentes
 * - Ideal para procesar muchas tareas pequeñas
 * 
 * SALIDA ESPERADA:
 * 10 tareas se ejecutan usando un pool de 3 threads.
 * Los threads son reutilizados para ejecutar todas las tareas.
 * Vemos que los mismos 3 threads manejan todas las 10 tareas.
 * 
 * ============================================================================
 */
public class ExecutorDemo {
    
    /**
     * Clase que representa una tarea que se ejecutará en el pool.
     * Esta tarea simplemente imprime información y duerme un tiempo.
     */
    public static class TareaProceso implements Runnable {
        private int numeroTarea;
        
        // Constructor
        public TareaProceso(int numeroTarea) {
            this.numeroTarea = numeroTarea;
        }
        
        /**
         * Método run que contiene la lógica de la tarea.
         */
        @Override
        public void run() {
            // Obtenemos el nombre del thread actual (del pool)
            String nombreThread = Thread.currentThread().getName();
            
            // Imprimimos que la tarea inició
            System.out.println("[" + nombreThread + "] Iniciando Tarea #" + numeroTarea);
            
            try {
                // Simulamos un trabajo que toma 2 segundos
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                // Si se interrumpe
                System.out.println("[" + nombreThread + "] Tarea #" + numeroTarea + 
                                 " fue interrumpida");
                Thread.currentThread().interrupt();
            }
            
            // Imprimimos que la tarea terminó
            System.out.println("[" + nombreThread + "] Finalizando Tarea #" + numeroTarea);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 4: EXECUTOR SERVICE ===\n");
        
        // Creamos un ExecutorService con un pool de 3 threads
        // Esto significa que como máximo 3 threads ejecutarán concurrentemente
        // Las otras tareas esperarán hasta que un thread se libere
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        System.out.println("Pool creado con 3 threads\n");
        System.out.println("Enviando 10 tareas al executor...\n");
        
        // Enviamos 10 tareas al executor
        for (int i = 1; i <= 10; i++) {
            // Creamos una tarea
            Runnable tarea = new TareaProceso(i);
            
            // La enviamos al executor
            // El executor la ejecutará en alguno de los threads del pool
            // Si todos los threads están ocupados, la tarea esperará
            executor.execute(tarea);
        }
        
        System.out.println("\nTodas las tareas fueron enviadas al pool\n");
        
        // IMPORTANTE: Llamamos a shutdown() para indicar que no se enviarán más tareas
        // Esto NO detiene el executor inmediatamente
        // El executor seguirá ejecutando tareas encoladas
        executor.shutdown();
        
        System.out.println("shutdown() llamado - no se aceptarán nuevas tareas\n");
        
        try {
            // awaitTermination() espera a que TODAS las tareas terminen
            // El parámetro es un timeout (tiempo máximo de espera)
            // Si todas las tareas terminan dentro del tiempo, devuelve true
            // Si se agota el tiempo, devuelve false
            if (executor.awaitTermination(15, TimeUnit.SECONDS)) {
                System.out.println("\nTodas las tareas completaron dentro del tiempo límite");
            } else {
                System.out.println("\nTimeout: algunas tareas aún estaban ejecutándose");
                // shutdownNow() detiene forzadamente el executor
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            // Si el thread actual es interrumpido durante la espera
            System.out.println("Main thread fue interrumpido");
            executor.shutdownNow();
        }
        
        System.out.println("\nEjercicio completado");
    }
}
