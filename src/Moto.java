/**
 * Vehículo tipo motocicleta. Aplica un 10% de descuento cuando se alquila
 * por más de 5 días.
 */
public class Moto implements Alquilable {

    private String cilindrada;
    private double precioBasePorDia;

    public Moto(String cilindrada, double precioBasePorDia) {
        this.cilindrada = cilindrada;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        if (dias > 5) {
            return (precioBasePorDia * dias) * 0.90;
        }
        return precioBasePorDia * dias;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Moto Cilindrada: " + cilindrada + " (Aplica 10% desc. > 5 días)");
    }
}
