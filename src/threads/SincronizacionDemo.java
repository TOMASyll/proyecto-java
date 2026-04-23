package threads;

/**
 * ============================================================================
 * EJERCICIO 3: SincronizacionDemo - Sincronización de Threads
 * ============================================================================
 * 
 * CONCEPTO:
 * Cuando múltiples threads acceden al mismo recurso simultáneamente,
 * pueden ocurrir problemas de condición de carrera (race condition).
 * La sincronización (synchronized) asegura que solo UN thread
 * acceda a un recurso crítico a la vez.
 * 
 * ¿POR QUÉ ES ÚTIL?
 * - Previene datos corruptos cuando múltiples threads modifican lo mismo
 * - Garantiza consistencia e integridad de datos compartidos
 * - Essential para aplicaciones multi-thread con datos compartidos
 * 
 * SALIDA ESPERADA:
 * Dos threads (Depositante y Retirante) modifican una cuenta bancaria.
 * Sin sincronización, el saldo sería inconsistente.
 * Con synchronized, las operaciones son atómicas y el saldo es correcto.
 * 
 * ============================================================================
 */
public class SincronizacionDemo {
    
    /**
     * Clase que representa una cuenta bancaria.
     * El saldo es un recurso compartido que múltiples threads pueden acceder.
     */
    public static class CuentaBancaria {
        // El saldo es la variable compartida
        private double saldo;
        
        // Constructor
        public CuentaBancaria(double saldoInicial) {
            this.saldo = saldoInicial;
        }
        
        /**
         * Método sincronizado para depositar dinero.
         * synchronized asegura que solo un thread ejecute este método a la vez
         * para esta instancia de CuentaBancaria.
         */
        public synchronized void depositar(double cantidad) {
            // Imprimimos el saldo antes de depositar
            double saldoAnterior = saldo;
            
            // Simulamos una operación que toma tiempo
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Realizamos el depósito
            saldo += cantidad;
            
            // Imprimimos la operación realizada
            System.out.println("[" + Thread.currentThread().getName() + "] " +
                             "Depositó: $" + cantidad + 
                             " | Saldo anterior: $" + saldoAnterior + 
                             " | Saldo actual: $" + saldo);
        }
        
        /**
         * Método sincronizado para retirar dinero.
         * Con synchronized, las operaciones de depositar y retirar
         * nunca ocurren simultáneamente sobre la misma cuenta.
         */
        public synchronized void retirar(double cantidad) {
            // Imprimimos el saldo antes de retirar
            double saldoAnterior = saldo;
            
            // Validamos que hay suficiente saldo (protegido por sincronización)
            if (saldoAnterior >= cantidad) {
                // Simulamos una operación que toma tiempo
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                // Realizamos el retiro
                saldo -= cantidad;
                
                // Imprimimos la operación realizada
                System.out.println("[" + Thread.currentThread().getName() + "] " +
                                 "Retiró: $" + cantidad + 
                                 " | Saldo anterior: $" + saldoAnterior + 
                                 " | Saldo actual: $" + saldo);
            } else {
                // Si no hay suficiente saldo
                System.out.println("[" + Thread.currentThread().getName() + "] " +
                                 "NO PUEDE RETIRAR: $" + cantidad + 
                                 " (Saldo disponible: $" + saldoAnterior + ")");
            }
        }
        
        /**
         * Método sincronizado para consultar el saldo actual.
         */
        public synchronized double consultarSaldo() {
            return saldo;
        }
    }
    
    /**
     * Clase que representa a un depositante de dinero.
     */
    public static class Depositante extends Thread {
        private CuentaBancaria cuenta;
        private double cantidad;
        private int veces;
        
        public Depositante(CuentaBancaria cuenta, double cantidad, int veces) {
            this.cuenta = cuenta;
            this.cantidad = cantidad;
            this.veces = veces;
            this.setName("Depositante");
        }
        
        @Override
        public void run() {
            // Realiza múltiples depósitos
            for (int i = 0; i < veces; i++) {
                cuenta.depositar(cantidad);
            }
            System.out.println("[" + getName() + "] Terminó de depositar");
        }
    }
    
    /**
     * Clase que representa a un retirante de dinero.
     */
    public static class Retirante extends Thread {
        private CuentaBancaria cuenta;
        private double cantidad;
        private int veces;
        
        public Retirante(CuentaBancaria cuenta, double cantidad, int veces) {
            this.cuenta = cuenta;
            this.cantidad = cantidad;
            this.veces = veces;
            this.setName("Retirante");
        }
        
        @Override
        public void run() {
            // Realiza múltiples retiros
            for (int i = 0; i < veces; i++) {
                cuenta.retirar(cantidad);
            }
            System.out.println("[" + getName() + "] Terminó de retirar");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: SINCRONIZACIÓN ===\n");
        
        // Creamos una cuenta bancaria con saldo inicial de $1000
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        
        System.out.println("Saldo inicial: $" + cuenta.consultarSaldo() + "\n");
        
        // Creamos un thread depositante que deposita $100 tres veces
        Depositante depositante = new Depositante(cuenta, 100, 3);
        
        // Creamos un thread retirante que retira $150 dos veces
        Retirante retirante = new Retirante(cuenta, 150, 2);
        
        System.out.println("Iniciando operaciones simultáneas...\n");
        
        // Iniciamos ambos threads
        // Gracias a synchronized, las operaciones son seguras
        depositante.start();
        retirante.start();
        
        // Esperamos a que ambos threads terminen
        try {
            depositante.join();
            retirante.join();
        } catch (InterruptedException e) {
            System.out.println("Main fue interrumpido");
        }
        
        // Imprimimos el saldo final
        System.out.println("\nSaldo final: $" + cuenta.consultarSaldo());
        System.out.println("\nCálculo esperado: 1000 + (100*3) - (150*2) = $1000");
    }
}
