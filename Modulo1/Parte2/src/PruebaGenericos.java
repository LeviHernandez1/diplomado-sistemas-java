public class PruebaGenericos {
    public static void main(String[] args) {
        System.out.println("Prueba de clases y metodos genericos");
        // Clase objeto = new Clase();
        // Clase<Clase generica> objeto = new Clase<Clase generica>();
        // Clase<Clase generica> objeto = new Clase<>(); Sintaxis simplificada

        ClaseGenerica<String, Integer> objetoG1 = new ClaseGenerica<String, Integer>();
        objetoG1.aEntero = 5;
        objetoG1.aGenerico = "Hola";
        objetoG1.imprime();
        System.out.println(objetoG1.compara("Mundo")); // False

        ClaseGenerica<Cliente, String> objetoG2 = new ClaseGenerica<Cliente, String>();
        objetoG2.aEntero = 4;
        objetoG2.aGenerico = new Cliente();
        objetoG2.aGenerico.setNombreCompleto("Laura");
        objetoG2.aGenerico.setEdad(55);
        objetoG2.aGenerico.setCorreo("laura@correo.com");
        objetoG2.aGenerico.setSaldo(100);

        objetoG2.imprime();
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombreCompleto("Laura");
        objetoG2.aGenerico.setEdad(55);
        objetoG2.aGenerico.setCorreo("laura@correo.com");
        objetoG2.aGenerico.setSaldo(200);
        System.out.println(objetoG2.compara(nuevoCliente)); // false

        System.out.println("Equals = " + nuevoCliente.equals(objetoG2.aGenerico));

        ClaseGenerica<Double, Boolean> objetoG3 = new ClaseGenerica<>();
        objetoG3.aEntero = 5;
        objetoG3.aGenerico = 3.5;
        objetoG3.imprime();
        System.out.println(objetoG3.compara(3.5)); // true


    }
}
