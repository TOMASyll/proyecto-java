package service;

import java.util.List;
import model.ResultadoCarrera;

/**
 * ============================================================================
 * INTERFAZ CarreraService
 * 
 * PRINCIPIO SOLID: Dependency Inversion + Single Responsibility
 * Define el contrato para operaciones de negocio relacionadas con carreras.
 * Actúa como capa intermedia entre Carrera y Repository.
 * 
 * CAPAS:
 * Carrera (simulator) → CarreraService → CarreraRepository → BD
 * 
 * VENTAJA:
 * - Lógica de negocio separada de persistencia
 * - Posibilidad de agregar validaciones, transformaciones, etc.
 * ============================================================================
 */
public interface CarreraService {
    
    /**
     * Guarda el resultado de una carrera.
     * 
     * @param resultado el resultado a guardar
     * @throws Exception si hay error
     */
    void guardarResultado(ResultadoCarrera resultado) throws Exception;
    
    /**
     * Obtiene el historial de todas las carreras.
     * 
     * @return lista de carreras guardadas
     * @throws Exception si hay error
     */
    List<ResultadoCarrera> obtenerHistorial() throws Exception;
}
