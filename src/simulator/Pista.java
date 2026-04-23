package simulator;

import java.util.List;

/**
 * ============================================================================
 * CLASE Pista - Visualización de la Carrera
 * 
 * Responsabilidad única: mostrar la pista de carreras con barra de progreso
 * para cada caballo de manera visual.
 * 
 * CONCEPTO:
 * Este sistema de visualización usa:
 * - Códigos ANSI para limpiar pantalla (\033[H\033[2J)
 * - Barras de progreso con caracteres █ (lleno) y ░ (vacío)
 * - Emojis para identificación rápida de cada caballo
 * 
 * Los datos se leen de objetos Caballo que están siendo modificados
 * simultáneamente por sus threads. El acceso es seguro porque usamos
 * getProgreso() sincronizado de Caballo.
 * ============================================================================
 */
public class Pista {
    
    // Ancho de la barra de progreso en caracteres
    private static final int ANCHO_BARRA = 20;
    
    /**
     * Muestra la pista con todos los caballos y sus barras de progreso.
     * 
     * PROCESO:
     * 1. Limpia la pantalla
     * 2. Muestra título de carrera
     * 3. Para cada caballo: emoji + nombre + barra de progreso + porcentaje
     * 4. Si hay ganador, añade 🏆 al final
     * 
     * THREAD-SAFETY:
     * - Accede a getProgreso() que es synchronized
     * - Garantiza lectura consistente del estado
     * 
     * @param caballos lista de caballos en carrera
     */
    public static void mostrarPista(List<Caballo> caballos) {
        // Limpiar pantalla (códigos ANSI)
        System.out.print("\033[H\033[2J");
        System.out.flush();
        
        // Título de la carrera
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     🏁 CARRERA DE CABALLOS EN VIVO 🏁      ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Mostrar cada caballo con su barra de progreso
        for (Caballo caballo : caballos) {
            mostrarCaballo(caballo);
        }
        
        System.out.println("\n" + "═".repeat(50));
    }
    
    /**
     * Muestra un caballo individual con su barra de progreso.
     * 
     * Formato:
     * ⚡ Rayo      : ████████████░░░░░░░░ 60%  (o 🏆 ¡GANADOR! si termina)
     * 
     * @param caballo el caballo a mostrar
     */
    private static void mostrarCaballo(Caballo caballo) {
        // Obtener progreso de forma sincronizada
        int progreso = caballo.getProgreso();
        
        // Limitar progreso a 100 para la visualización
        progreso = Math.min(progreso, 100);
        
        // Calcular cantidad de bloques llenos (█) y vacíos (░)
        int bloquesFull = (progreso * ANCHO_BARRA) / 100;
        int bloquesVacios = ANCHO_BARRA - bloquesFull;
        
        // Construir barra de progreso
        String barra = "█".repeat(bloquesFull) + "░".repeat(bloquesVacios);
        
        // Construir línea con emoji, nombre, barra y porcentaje
        String linea = String.format("%s %-10s: %s %3d%%",
            caballo.getEmoji(),
            caballo.getNombre(),
            barra,
            progreso
        );
        
        // Si es ganador, añadir trofeo
        if (caballo.isGanador()) {
            linea += "  🏆 ¡GANADOR!";
        }
        
        System.out.println(linea);
    }
}
