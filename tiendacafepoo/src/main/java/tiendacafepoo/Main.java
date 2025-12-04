package tiendacafepoo;

public class Main {
    public static void main(String[] args) {
        // Instanciando cafés de diferentes regiones de Colombia
        Cafe cafeNariño = new Cafe("Café de Nariño", "Nariño", 25000, 10);
        Cafe cafeAntioquia = new Cafe("Café de Antioquia", "Antioquia", 22000, 8);
        Cafe cafeHuila = new Cafe("Café del Huila", "Huila", 24000, 12);

        // Mostrar información y precio total de cada café
        System.out.println("=== Inventario de Café Colombiano ===\n");

        cafeNariño.mostrarInformacion();
        System.out.println("Precio total: $" + cafeNariño.calcularPrecioTotal() + " COP\n");

        cafeAntioquia.mostrarInformacion();
        System.out.println("Precio total: $" + cafeAntioquia.calcularPrecioTotal() + " COP\n");

        cafeHuila.mostrarInformacion();
        System.out.println("Precio total: $" + cafeHuila.calcularPrecioTotal() + " COP\n");

        // Actualizar cantidad de uno de los cafés
        System.out.println("=== Actualización de inventario ===\n");
        cafeAntioquia.actualizarCantidad(15);
        cafeAntioquia.mostrarInformacion();
        System.out.println("Precio total actualizado: $" + cafeAntioquia.calcularPrecioTotal() + " COP\n");

        // Ejemplo del método adicional aplicarDescuento (rama mejoras)
        System.out.println("=== Aplicando descuento al Café de Nariño ===\n");
        cafeNariño.aplicarDescuento(10); // 10% de descuento
        cafeNariño.mostrarInformacion();
        System.out.println("Precio total con descuento: $" + cafeNariño.calcularPrecioTotal() + " COP");
    }
}
