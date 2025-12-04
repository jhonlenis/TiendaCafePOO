package tiendacafepoo;

public class Cafe {
    // Atributos
    private String nombre;
    private String region;
    private double precioPorKilo;
    private double cantidadEnKilos;

    // Constructor
    public Cafe(String nombre, String region, double precioPorKilo, double cantidadEnKilos) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precioPorKilo;
        this.cantidadEnKilos = cantidadEnKilos;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Región: " + region);
        System.out.println("Precio por kilo: $" + precioPorKilo + " COP");
        System.out.println("Cantidad disponible: " + cantidadEnKilos + " kg");
    }

    // Método para calcular precio total
    public double calcularPrecioTotal() {
        return precioPorKilo * cantidadEnKilos;
    }

    // Método para actualizar cantidad
    public void actualizarCantidad(double nuevaCantidad) {
        this.cantidadEnKilos = nuevaCantidad;
    }

    // Método adicional para la rama "mejoras"
    public void aplicarDescuento(double porcentaje) {
        precioPorKilo = precioPorKilo - (precioPorKilo * porcentaje / 100);
    }
}
