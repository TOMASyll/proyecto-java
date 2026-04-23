package repository;

import java.util.List;
import model.ResultadoCarrera;

/**
 * ============================================================================
 * INTERFAZ CarreraRepository
 * 
 * PRINCIPIO SOLID: Dependency Inversion
 * Define el contrato para operaciones de persistencia de carreras.
 * Las implementaciones concretas manejan los detalles de cómo
 * interactúan con la base de datos.
 * 
 * VENTAJAS:
 * - Desacoplamiento: Carrera no conoce detalles de la BD
 * - Testing: fácil crear mocks
 * - Flexibilidad: cambiar BD sin afectar código de negocio
 * ============================================================================
 */
public interface CarreraRepository {
    
    /**
     * Guarda el resultado de una carrera en la base de datos.
     * 
     * @param resultado el resultado a guardar
     * @throws Exception si hay error en la BD
     */
    void guardar(ResultadoCarrera resultado) throws Exception;
    
    /**
     * Obtiene el historial completo de carreras.
     * 
     * @return lista de todas las carreras guardadas
     * @throws Exception si hay error en la BD
     */
    List<ResultadoCarrera> obtenerHistorial() throws Exception;
}
