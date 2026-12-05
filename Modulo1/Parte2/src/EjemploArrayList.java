import java.util.ArrayList;
import java.util.Collections;

public class EjemploArrayList {
    public static void main(String[] args) {
        System.out.println("Ejemplo de ArrayList");

        ArrayList<String> estiduantes = new ArrayList<String>(); // Parametrisable agregando String en new
        ArrayList<Double> calificaciones = new  ArrayList<>(); // omitiendo el parametro en new que tambien funciona
        ArrayList<Cliente> clientes = new  ArrayList<>();

        // Agregar elementos a la coleccion
        estiduantes.add("Jose");
        estiduantes.add("Luis");
        estiduantes.add("Jesus");
        estiduantes.add("Renata");

        System.out.println("Estudiantes: " +  estiduantes);
        double d1 = 10.0;
        calificaciones.add(5.34);
        calificaciones.add(8.12);
        calificaciones.add(9.22);
        calificaciones.add(10.0);
        calificaciones.add(d1);
        System.out.println("calificaciones = " + calificaciones);

        Cliente c1 = new  Cliente();
        c1.setNombre("Laura");
        c1.setCorreo("laura@unam.mx");

        clientes.add(c1);
        clientes.add(new  Cliente());
        System.out.println("clientes = " + clientes);

        // Numero de elementos actuales
        System.out.println("# de estudiantes: " + estiduantes.size());
        System.out.println("# de calificaciones: " + calificaciones.size());
        System.out.println("# de clientes: " + clientes.size());

        // Extraer elementos individuales
        System.out.println("Segundo estudiante: " + estiduantes.get(1));
        //System.out.println("Primera calificacion = " + calificaciones.getFirst()); // getFirst() = get(0) no abilitado en java 17
        System.out.println("Primera calificacion = " + calificaciones.get(0));
        System.out.println("Ultima calificacion = " + calificaciones.get(calificaciones.size()-1)); // getLast() = get(coleccion.size()-1) no abilitado en java 17

        System.out.println("isEmpty() de estudiantes: " + estiduantes.isEmpty()); // Se pregunta si esta basia una coleccion

        // add (indice, elemento)
        estiduantes.add(2,"Jair");
        calificaciones.add(2,8.88);
        System.out.println("estiduantes = " + estiduantes);
        System.out.println("Calificaciones: " +  calificaciones);

        // Cambiar el contenido de una posicion (indice)
        estiduantes.set(3,"Mauricio");
        calificaciones.set(1,7.77);
        System.out.println("estiduantes = " + estiduantes);
        System.out.println("Calificaciones: " +  calificaciones);

        //Eliminar un elemento
        System.out.println("remove(2): " + estiduantes.remove(2)); // COn 20 regresa Exception in thread "main" java.lang.IndexOutOfBoundsException
        estiduantes.add("Luis"); // otro Luis
        System.out.println("remove(Luis): " + estiduantes.remove("Luis")); // Primero pregunta si existe y si lo encuentra los elimina, elimina al primero que cumpla con las caracteristicas

        System.out.println("estiduantes = " + estiduantes);


        System.out.println("Calificaciones: " +  calificaciones);

        Cliente c2 = new  Cliente();
        c2.setCorreo("nuevo correo");
        clientes.remove(c2); //Elimina algun elemento ? si por que internamente usa equals()
        System.out.println("clientes = " + clientes);
        System.out.println("# de clientes = " + clientes.size());

        Collections.sort(estiduantes); // Ordena los datos de nombres de estudiantes
        System.out.println("estiduantes = " + estiduantes);

        Collections.sort(calificaciones);
        System.out.println("calificaciones = " + calificaciones);

        //Collections.sort(clientes);
        //System.out.println("clientes = " + clientes);

    }
}
