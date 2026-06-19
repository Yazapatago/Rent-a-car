/**
 * Interfaz que define el contrato para los vehículos que se pueden recargar.
 * Permite la herencia múltiple de tipos junto con {@link Alquilable}.
 */
public interface Cargable {

    /**
     * Simula la recarga de la batería del vehículo.
     */
    void cargarBateria();
}
