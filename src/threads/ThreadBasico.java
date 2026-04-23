package threads;

/**
 * ============================================================================
 * EJERCICIO 1: ThreadBasico - Concepto Fundamental de Threads
 * ============================================================================
 * 
 * CONCEPTO:
 * Un Thread es una línea de ejecución independiente dentro de un programa.
 * La forma más básica es heredar de la clase Thread e implementar el método run().
 * 
 * ¿POR QUÉ ES ÚTIL?
 * - Permite ejecutar múltiples tareas de forma concurrente
 * - Mejora la responsividad de aplicaciones interactivas
 * - Aprovecha mejor los procesadores multi-núcleo
 * 
 * SALIDA ESPERADA:
 * El programa mostrará múltiples mensajes intercalados de diferentes threads
 * ejecutándose simultáneamente, cada uno imprimiendo números del 1 al 5.
 * 
 * ============================================================================
 */
public class ThreadBasico {
    
    /**
     * Clase interna que extiende Thread.
     * Cada instancia representa un thread independiente.
     */
    public static class MiThread extends Thread {
        // Variable de instancia para identificar el thread
        private String nombre;
        private int id;
        
        // Constructor que recibe el nombre del thread
        public MiThread(String nombre, int id) {
            this.nombre = nombre;
            this.id = id;
        }
        
        /**
         * Método run() contiene el código que se ejecutará en este thread.
         * Este método es ejecutado cuando llamamos a start().
         */
        @Override
        public void run() {
            // Ciclo para imprimir 5 mensajes
            for (int i = 1; i <= 5; i++) {
                // Imprime el identificador del thread usando Thread.currentThread()
                // Así vemos qué thread está imprimiendo en este momento
                System.out.println("[" + nombre + " ID:" + id + "] Mensaje " + i);
                
                try {
                    // sleep() pausa el thread actual durante milisegundos
                    // 500 ms = medio segundo
                    // Esto permite que otros threads puedan ejecutarse
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    // InterruptedException se lanza si otro thread interrumpe este thread
                    // durante el sleep()
                    System.out.println("[" + nombre + "] Fue interrumpido");
                }
            }
            // Cuando run() termina, el thread finaliza automáticamente
            System.out.println("[" + nombre + "] ¡Terminó!");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: THREAD BÁSICO ===\n");
        
        // Creamos 3 threads diferentes
        MiThread thread1 = new MiThread("Thread-1", 1);
        MiThread thread2 = new MiThread("Thread-2", 2);
        MiThread thread3 = new MiThread("Thread-3", 3);
        
        // IMPORTANTE: Llamar a start() NO a run()
        // start() crea un nuevo hilo de ejecución y llama a run() en él
        // Si llamamos directamente a run(), se ejecuta en el thread actual (secuencial)
        System.out.println("Iniciando threads...\n");
        thread1.start();
        thread2.start();
        thread3.start();
        
        // El main thread continúa ejecutándose mientras los otros threads corren
        System.out.println("Main thread finalizado (los otros threads aún pueden estar activos)\n");
    }
}
