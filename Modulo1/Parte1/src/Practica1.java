import java.util.Scanner;
public class Practica1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Automovil[] automoviles = new Automovil[3]; // Arreglo para almacenar los automoviles
		int i;
		String marca;
        String modelo;
        int anio;
        double precio;
        boolean disponible;
		
        System.out.println("Práctica1");
		System.out.println("I. Captura de datos");
        for (i = 0; i < automoviles.length; i++) {
            System.out.println("\tAuto " + (i + 1));
            
			System.out.print("\t\tMarca: ");	marca = teclado.nextLine();
            System.out.print("\t\tModelo: ");	modelo = teclado.nextLine();
            System.out.print("\t\tAño: ");	anio = teclado.nextInt();
            System.out.print("\t\tPrecio: $");precio = teclado.nextDouble();
            System.out.print("\t\tDisponible (true/false): "); disponible = teclado.nextBoolean();

            teclado.nextLine();

            automoviles[i] = new Automovil(marca, modelo, anio, precio, disponible);
        }

        // Mostrar automoviles registrados
        System.out.println("\nII. Automóviles en el catálogo");
		precio=0;
        for (i = 0; i < automoviles.length; i++) {
            System.out.println ("\t"+automoviles[i]);
			precio += automoviles[i].getPrecio();
		}
		System.out.println ("\n\tPrecio promedio: $"+(precio/3));
		
        // Modificar el precio del primer automovil
        System.out.println("\nIII. Actualización de precio del primer auto");
		System.out.println("\tDatos originales del auto: "+automoviles[0]);
		
        System.out.print("\tNuevo precio del primer automovil: $");
        automoviles[0].setPrecio(teclado.nextDouble());
		
		System.out.println("\tDatos finales del auto: "+automoviles[0]);
        

		
        // Mostrar automoviles disponibles
        System.out.println("\nIV. OPCIONAL. Automoviles disponibles para venta con 10% de descuento");

        for (i = 0; i < automoviles.length; i++) {
            if (automoviles[i].getDisponible()) {
				automoviles[i].aplicaDescuento (10);
				System.out.println ("\t"+automoviles[i]);
            }
        }


        teclado.close();
		System.out.println ("\nFIN de la práctica 1");
    }

}

