public class Herencia {
    public static void main(String[] args) {
        System.out.println("Herencia");
        // Se comenta para el tema de abstract
        /*
        Usuario objeto1 = new Usuario();
        System.out.println("objeto1 = " + objeto1);
        objeto1.atributoPublico = "Hola";
        objeto1.setEdad(5);
        System.out.println(objeto1.atributoPublico);
        System.out.println("objeto1 = " + objeto1);

        
        Cliente objeto2 = new Cliente();
        objeto2.setEdad(22);
        System.out.println("objeto2 = " + objeto2);
        System.out.println(objeto2.getCorreo()); // Tiene getCorreo porque es Usuario
        System.out.println(objeto2.getPlan()); // Tiene getPlan porque es Cliente
        System.out.println(objeto2.atributoPublico);
        
        Conductor objeto3 = new Conductor();
        objeto3.setEdad(29);
        System.out.println("objeto3 = " + objeto3);

        // final
        System.out.println("\n\nfinal");
        final int IVA = 16; // Valor inmutable por lo que se convierte en una constante, se estila en nombre de la variable en mayusculas
        System.out.println("iva = " + IVA);
        //iva = 15; // Con el final en la variable marca error por que no se puede cambiar
        //System.out.println("iva = " + iva);

        // Polimorfismo
        System.out.println(objeto1.toString()); // toString() es el de Usuario
        System.out.println(objeto2.toString()); // toString() el el de CLiente

        System.out.println(objeto1.getNombre()); // getNombre() es el de Usuario
        System.out.println(objeto2.getNombre()); // getNombre() es el de Usuario

        objeto1.setEdad(30); // Se comporta como Usuario
        objeto2.setEdad(30); // Se comporta como Usuario
        objeto3.setEdad(30); // Se comporta como Conductor

        Usuario[] personas = new Usuario[5];
        personas[0] = new Usuario();
        personas[1] = new Usuario("abc");
        personas[2] = new Usuario("Levi");

        personas[3] = new Cliente();
        personas[4] = new Conductor();

        for (int i = 0; i < personas.length; i++) {
            System.out.println(personas[i]);
        }
        
        Cliente[] clientes = new Cliente[3];
        clientes[0] = new Cliente();
        // clientes[1] = new Usuario(); // No se puede poor que Usuario no e cliente
        // clientes[2] = new Conductor(); // NO se puede por que usuario no es Conductor
        
        Usuario objeto4 = new Cliente();
        // SuperClase objeto = new SubClase(); // Esto si se puede
        System.out.println("objeto4 = " + objeto4);

         */

    }
}
