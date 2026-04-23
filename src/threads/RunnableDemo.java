package threads;

/**
 * ============================================================================
 * EJERCICIO 2: RunnableDemo - Interface Runnable
 * ============================================================================
 * 
 * CONCEPTO:
 * La interfaz Runnable es una alternativa a extender Thread.
 * Proporciona mayor flexibilidad porque la clase puede extender otra clase.
 * Se implementa el método run() sin heredar de Thread.
 * 
 * ¿POR QUÉ ES ÚTIL?
 * - Una clase puede extender otra clase Y implementar Runnable
 * - Mejor diseño: Thread es un "cómo" ejecutar, Runnable es "qué" ejecutar
 * - Permite separar la lógica del trabajo de la mecánica de threading
 * 
 * SALIDA ESPERADA:
 * Dos threads ejecutándose concurrentemente:
 * - Uno cuenta números pares (0, 2, 4, 6, 8)
 * - Otro cuenta números impares (1, 3, 5, 7, 9)
 * Los números pueden estar intercalados demostrando la concurrencia.
 * 
 * ============================================================================
 */
public class RunnableDemo {
    
    /**
     * Clase que implementa Runnable (no extiende Thread).
     * Puede extender otra clase si es necesario.
     */
    public static class ContadorTarea implements Runnable {
        // Variables de instancia
        private String nombre;
        private int inicio;
        private int fin;
        private int paso;
        
        // Constructor
        public ContadorTarea(String nombre, int inicio, int fin, int paso) {
            this.nombre = nombre;
            this.inicio = inicio;
            this.fin = fin;
            this.paso = paso;
        }
        
        /**
         * Implementamos el método run() requerido por Runnable.
         * El código aquí se ejecutará en un thread separado.
         */
        @Override
        public void run() {
            // Imprimimos el identificador del thread actual usando Thread.currentThread()
            System.out.println("[" + nombre + "] Iniciando (Thread: " + 
                             Thread.currentThread().getName() + ")");
            
            // Ciclo que cuenta desde inicio hasta fin con el paso indicado
            for (int i = inicio; i < fin; i += paso) {
                // Imprimimos cada número con identificación del thread
                System.out.println("[" + nombre + "] Número: " + i);
                
                try {
                    // El thread se duerme 300 ms para que se vea bien el intercalado
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    // Si otro thread interrumpe durante sleep
                    System.out.println("[" + nombre + "] Fue interrumpido durante ejecución");
                    // Restauramos el estado de interrupción (buena práctica)
                    Thread.currentThread().interrupt();
                }
            }
            
            // Mensaje al finalizar
            System.out.println("[" + nombre + "] ¡Completó!");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: RUNNABLE DEMO ===\n");
        
        // Creamos dos tareas Runnable
        // Tarea 1: números pares del 0 al 10
        Runnable tarePares = new ContadorTarea("Pares", 0, 10, 2);
        // Tarea 2: números impares del 1 al 10
        Runnable tareaImpares = new ContadorTarea("Impares", 1, 10, 2);
        
        // Para ejecutar un Runnable en un thread separado, 
        // debemos crear un objeto Thread y pasarle el Runnable
        Thread thread1 = new Thread(tarePares);
        Thread thread2 = new Thread(tareaImpares);
        
        // Podemos establecer nombres descriptivos a los threads (opcional pero útil)
        thread1.setName("Contador-Pares");
        thread2.setName("Contador-Impares");
        
        System.out.println("Iniciando dos contadores simultáneamente...\n");
        
        // Iniciamos ambos threads
        thread1.start();
        thread2.start();
        
        // El main thread continúa y finaliza
        System.out.println("Main thread finalizado\n");
    }
}
