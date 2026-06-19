/**
 * Vehículo eléctrico. Implementa dos interfaces (herencia múltiple de tipos):
 * {@link Alquilable} y {@link Cargable}.
 *
 * Al precio base por día se le suma un cargo fijo de $20.00 por concepto de
 * "mantenimiento de batería".
 */
public class AutoElectrico implements Alquilable, Cargable {

    private static final double CARGO_MANTENIMIENTO_BATERIA = 20.00;

    private String modelo;
    private double precioBasePorDia;

    public AutoElectrico(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        return (precioBasePorDia * dias) + CARGO_MANTENIMIENTO_BATERIA;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Auto Eléctrico: " + modelo + " (Incluye seguro de batería)");
    }

    @Override
    public void cargarBateria() {
        System.out.println("Conectando el " + modelo
                + " a la estación de carga rápida... ¡Batería al 100%!");
    }
}
