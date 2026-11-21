public class Instanciacion {
    public static void main(String[] args) {
        System.out.println("Ejemplo de instanciacion");

        // Instanciación
        // Clase objeto;
        // Clase objeto = new Clase();

        // Para hacer uso de un atributo:
        // objeto.atributo

        //Para hacer uso (ejecutar) un método:
        // objeto.metodo(valores de entrada)

        Casa casaLevi = new Casa();
        // Atributos
        casaLevi.precio = -10000000;
        casaLevi.jardin = true;
        casaLevi.recamaras = -4;
        casaLevi.color = "Rojo";
        casaLevi.direccion = "C. central N.12 col. coyoacan, CDMX";

        casaLevi.imprime();
        System.out.println("Casa de Levi: " + casaLevi);
        System.out.println("\tPrecio: $" + casaLevi.precio);
        System.out.println("\tTiene jardin ?: " + casaLevi.jardin);
        System.out.println("\tColor : " + casaLevi.color);
        System.out.println("\tDomicilio: " + casaLevi.direccion);


        Casa casaAdriana = new Casa();

        casaLevi.imprime();
        System.out.println("Casa de Adriana: " + casaAdriana);
        System.out.println("\tPrecio: $" + casaAdriana.precio);
        System.out.println("\tTiene jardin ?: " + casaAdriana.jardin);
        System.out.println("\tColor : " + casaAdriana.color);
        System.out.println("\tDomicilio: " + casaAdriana.direccion);

        Casa casaValeria = new Casa();
        casaValeria = casaLevi;
        casaLevi.color = "Verde";
        casaLevi.imprime();
        System.out.println("Casa de Valeria: " + casaValeria);
        System.out.println("\tPrecio: $" + casaValeria.precio);
        System.out.println("\tTiene jardin ?: " + casaValeria.jardin);
        System.out.println("\tColor : " + casaValeria.color);
        System.out.println("\tDomicilio: " + casaValeria.direccion);
        System.out.println("\tPrecio de venta " + casaValeria.precioDeVenta());


        Casa casaMarco = new Casa('C');
        System.out.println("Casa de Marco: " + casaMarco);
        System.out.println("\tPrecio: $" + casaMarco.precio);
        System.out.println("\tTiene jardin ?: " + casaMarco.jardin);
        System.out.println("\tDomicilio: " + casaMarco.direccion);
        System.out.println("\tColor : " + casaMarco.color);



        // Arreglo de casas
        // tipo[] nombre = new tipo [tamaño]
        // int[] numeros = new int[5];
        Casa[] calle = new Casa[10]; // Arreglo que apuntarab a 10 casas
        calle[0] = new Casa();
        calle[1] = new Casa('A');
        calle[2] = new Casa('B');
        calle[3] = new Casa('C');
        calle[4] = new Casa(8762);
        calle[5] = casaValeria;
        calle[6] = casaAdriana;

        for (int i=0; i< calle.length; i++) {
            System.out.println("Casa " + i);
            // ¿Como ejecuto el metodo imprime del elemento i del arreglo?
            calle[i].imprime();
        }

    }
}
