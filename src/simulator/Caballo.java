package simulator;

/**
 * ============================================================================
 * CLASE Caballo - Extensión de Thread
 * 
 * CONCEPTO DE THREADING: 
 * Esta clase implementa un Runnable mediante extensión de Thread, permitiendo
 * que cada caballo corra independientemente en su propio hilo de ejecución.
 * 
 * USO DE SYNCHRONIZED:
 * El campo 'progreso' es volatile y cuenta con métodos synchronized porque:
 * - Múltiples threads acceden a progreso simultáneamente
 * - El thread principal (Pista) LEE progreso mientras Caballo lo MODIFICA
 * - Sin sincronización, podrían haber condiciones de carrera (race conditions)
 * - synchronized garantiza visibilidad de cambios entre threads
 * 
 * FLOW:
 * 1. run() ejecuta en thread separado
 * 2. Incrementa progreso aleatoriamente (1-10)
 * 3. Duerme el thread 100-300ms para simular movimiento
 * 4. Continúa hasta alcanzar 100 (finish line)
 * ============================================================================
 */
public class Caballo extends Thread {
    private String nombre;
    private String emoji;
    private volatile int progreso;  // volatile: cambios visibles entre threads
    private boolean ganador;
    
    /**
     * Constructor completo.
     * 
     * @param nombre nombre del caballo
     * @param emoji emoji para visualización
     */
    public Caballo(String nombre, String emoji) {
        this.nombre = nombre;
        this.emoji = emoji;
        this.progreso = 0;
        this.ganador = false;
    }
    
    // ==================== GETTERS SINCRONIZADOS ====================
    
    /**
     * Obtiene el progreso del caballo.
     * synchronized: protege lectura contra modificaciones simultáneas.
     * @return progreso actual (0-100+)
     */
    public synchronized int getProgreso() {
        return progreso;
    }
    
    /**
     * Incrementa el progreso del caballo.
     * synchronized: protege modificación contra accesos simultáneos.
     * @param incremento cantidad a sumar
     */
    public synchronized void incrementarProgreso(int incremento) {
        this.progreso += incremento;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    public boolean isGanador() {
        return ganador;
    }
    
    public void setGanador(boolean ganador) {
        this.ganador = ganador;
    }
    
    // ==================== RUN - EJECUCIÓN DEL THREAD ====================
    
    /**
     * run() es el método que ejecuta este thread.
     * 
     * PROCESO:
     * 1. Simula movimiento con incrementos aleatorios
     * 2. Duerme entre movimientos para simular tiempo
     * 3. Continúa hasta alcanzar la meta (100)
     * 
     * Cada thread ejecuta independientemente sin bloquear a otros.
     */
    @Override
    public void run() {
        System.out.println(String.format("[%s %s] ¡%s entra en la carrera!", emoji, Thread.currentThread().getName(), nombre));
        
        while (getProgreso() < 100) {
            try {
                // Simular movimiento: incremento aleatorio entre 1 y 10
                int incremento = (int) (Math.random() * 10) + 1;
                incrementarProgreso(incremento);
                
                // Simular tiempo de movimiento: 100-300ms
                long tiempoSuenio = (long) (Math.random() * 200) + 100;
                Thread.sleep(tiempoSuenio);
                
            } catch (InterruptedException e) {
                System.out.println(String.format("[ERROR] %s fue interrumpido: %s", nombre, e.getMessage()));
                break;
            }
        }
        
        System.out.println(String.format("[%s %s] ¡%s cruzó la meta!", emoji, Thread.currentThread().getName(), nombre));
    }
    
    @Override
    public String toString() {
        return String.format("%s %s (Progreso: %d)", emoji, nombre, getProgreso());
    }
}
