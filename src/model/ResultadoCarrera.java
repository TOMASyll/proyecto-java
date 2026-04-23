package model;

/**
 * ============================================================================
 * CLASE ResultadoCarrera - Modelo de Datos
 * 
 * Representa el resultado final de una carrera de caballos.
 * Responsabilidad única: almacenar datos de la carrera (SRP).
 * ============================================================================
 */
public class ResultadoCarrera {
    private int id;
    private String ganador;
    private String fecha;
    private long duracionMs;
    private String participantes;
    
    /**
     * Constructor sin argumentos (requerido para frameworks).
     */
    public ResultadoCarrera() {
        this.id = 0;
        this.ganador = "";
        this.fecha = "";
        this.duracionMs = 0;
        this.participantes = "";
    }
    
    /**
     * Constructor completo con todos los parámetros.
     * 
     * @param id identificador único de la carrera
     * @param ganador nombre del caballo ganador
     * @param fecha fecha de la carrera
     * @param duracionMs duración de la carrera en milisegundos
     * @param participantes nombres de todos los participantes separados por comas
     */
    public ResultadoCarrera(int id, String ganador, String fecha, long duracionMs, String participantes) {
        this.id = id;
        this.ganador = ganador;
        this.fecha = fecha;
        this.duracionMs = duracionMs;
        this.participantes = participantes;
    }
    
    /**
     * Constructor sin ID (usado al crear resultados nuevos).
     * El ID es asignado por la BD (AUTOINCREMENT).
     * 
     * @param ganador nombre del caballo ganador
     * @param fecha fecha de la carrera
     * @param duracionMs duración de la carrera en milisegundos
     * @param participantes nombres de todos los participantes
     */
    public ResultadoCarrera(String ganador, String fecha, long duracionMs, String participantes) {
        this.id = 0;
        this.ganador = ganador;
        this.fecha = fecha;
        this.duracionMs = duracionMs;
        this.participantes = participantes;
    }
    
    // ==================== GETTERS ====================
    
    public int getId() {
        return id;
    }
    
    public String getGanador() {
        return ganador;
    }
    
    public String getFecha() {
        return fecha;
    }
    
    public long getDuracionMs() {
        return duracionMs;
    }
    
    public String getParticipantes() {
        return participantes;
    }
    
    // ==================== SETTERS ====================
    
    public void setId(int id) {
        this.id = id;
    }
    
    public void setGanador(String ganador) {
        this.ganador = ganador;
    }
    
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public void setDuracionMs(long duracionMs) {
        this.duracionMs = duracionMs;
    }
    
    public void setParticipantes(String participantes) {
        this.participantes = participantes;
    }
    
    // ==================== MÉTODO toString ====================
    
    @Override
    public String toString() {
        return String.format(
            "ResultadoCarrera{" +
            "id=%d, ganador='%s', fecha='%s', duracionMs=%d, participantes='%s'" +
            "}",
            id, ganador, fecha, duracionMs, participantes
        );
    }
}
