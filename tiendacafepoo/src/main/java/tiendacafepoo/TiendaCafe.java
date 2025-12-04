package tiendacafepoo;
public class TiendaCafe {
    public static void main(String[] args) {
        // Instanciando cafés de diferentes regiones
        Cafe cafeNariño = new Cafe("Café de Nariño", "Nariño", 25000, 10);
        Cafe cafeAntioquia = new Cafe("Café de Antioquia", "Antioquia", 22000, 8);
        Cafe cafeHuila = new Cafe("Café del Huila", "Huila", 24000, 12);

        // Mostrar información
        System.out.println("=== Inventario de Café Colombiano ===");
        cafeNariño.mostrarInformacion();
        System.out.println("Precio total: $" + cafeNariño.calcularPrecioTotal() + " COP\n");

        cafeAntioquia.mostrarInformacion();
        System.out.println("Precio total: $" + cafeAntioquia.calcularPrecioTotal() + " COP\n");

        cafeHuila.mostrarInformacion();
        System.out.println("Precio total: $" + cafeHuila.calcularPrecioTotal() + " COP\n");

        // Actualizar cantidad
        System.out.println("=== Actualización de inventario ===");
        cafeAntioquia.actualizarCantidad(15);
        cafeAntioquia.mostrarInformacion();
        System.out.println("Precio total actualizado: $" + cafeAntioquia.calcularPrecioTotal() + " COP");
    }
}
