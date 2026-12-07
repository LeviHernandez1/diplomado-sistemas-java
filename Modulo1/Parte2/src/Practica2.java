///  Practica 2 carrito de compras
/// Realizo: Levi Marin Hernandez
import java.util.Scanner;

public class Practica2 {
    private static final double TASA_IVA = 0.16;

    public static void main(String[] args) {
        System.out.println("Bienvenido !\n");
        System.out.println("Tecle los códigos de los productos de la venta\n");

        Scanner sc = new Scanner(System.in);
        int cantidadProductos = 0;
        double subtotal = 0.0;
        boolean ventaActiva = true;

        while (ventaActiva) {
            System.out.print("Producto (<Enter> para salir): ");
            String codigo = sc.nextLine().trim();

            if (codigo.isEmpty()) {
                System.out.println("Fin de la venta\n");
                ventaActiva = false;
            } else {
                Producto producto = new Producto(codigo);

                if (!producto.existe()) {
                    System.out.println("    Producto INEXISTENTE\n");
                }else {
                    cantidadProductos++;
                    subtotal += producto.getPrecio();

                    System.out.println("    " + producto.toString());
                    System.out.println("    + Lleva " + cantidadProductos + " productos ($ " + subtotal + " antes del IVA)\n");
                }
            }
        }
        double iva = subtotal * TASA_IVA;
        double total = subtotal + iva;

        System.out.println("RESUMEN FINAL: " + cantidadProductos + " productos");
        System.out.println("Subtotal: $ " + subtotal);
        System.out.println("IVA:      $ " + iva);
        System.out.println("Total:    $ " + total);

        sc.close();
    }
}
