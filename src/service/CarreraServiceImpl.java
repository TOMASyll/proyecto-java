package service;

import java.util.List;
import model.ResultadoCarrera;
import repository.CarreraRepository;

/**
 * ============================================================================
 * CLASE CarreraServiceImpl - Implementación de Servicio
 * 
 * PATRÓN: Constructor Injection (Inyección de Dependencia)
 * Recibe CarreraRepository en el constructor, permitiendo flexibilidad
 * para diferentes implementaciones o mocks.
 * 
 * RESPONSABILIDAD:
 * Encapsular lógica de negocio relacionada con carreras y delegar
 * operaciones de persistencia al repository.
 * ============================================================================
 */
public class CarreraServiceImpl implements CarreraService {
    
    private CarreraRepository repository;
    
    /**
     * Constructor con inyección de dependencia.
     * 
     * VENTAJA:
     * - Desacoplamiento: no creamos repository aquí
     * - Testing: fácil pasar un mock
     * - Flexibilidad: cambiar implementación sin modificar esta clase
     * 
     * @param repository implementación de CarreraRepository
     */
    public CarreraServiceImpl(CarreraRepository repository) {
        this.repository = repository;
    }
    
    /**
     * Guarda el resultado de una carrera delegando al repository.
     * 
     * PUNTO DE EXTENSIÓN:
     * Aquí se podrían agregar validaciones, transformaciones,
     * logs, auditoría, etc. sin tocar Carrera ni Repository.
     * 
     * @param resultado carrera a guardar
     * @throws Exception si hay error
     */
    @Override
    public void guardarResultado(ResultadoCarrera resultado) throws Exception {
        // Podrían ir validaciones aquí
        if (resultado.getGanador() == null || resultado.getGanador().isEmpty()) {
            throw new IllegalArgumentException("El ganador no puede estar vacío");
        }
        
        // Delegar al repository
        repository.guardar(resultado);
    }
    
    /**
     * Obtiene el historial de carreras del repository.
     * 
     * @return lista de carreras guardadas
     * @throws Exception si hay error
     */
    @Override
    public List<ResultadoCarrera> obtenerHistorial() throws Exception {
        return repository.obtenerHistorial();
    }
}
