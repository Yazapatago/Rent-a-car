/**
 * Interfaz que define el contrato para cualquier vehículo que pueda alquilarse.
 */
public interface Alquilable {

    /**
     * Calcula el precio total del alquiler según la cantidad de días.
     *
     * @param dias número de días de alquiler
     * @return el precio total a pagar
     */
    double calcularPrecioAlquiler(int dias);

    /**
     * Método default con un mensaje genérico.
     * Cada clase concreta lo sobrescribe para mostrar su información específica.
     */
    default void mostrarDetalles() {
        System.out.println("Procesando cotización de vehículo...");
    }
}
