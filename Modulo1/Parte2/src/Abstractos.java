public class Abstractos {
    public static void main(String[] args) {
        System.out.println("Prueba del concepto de abstract");
        // Usuario objeto1 = new Usuario(); No se puede por que Usuario es abstracto
        Cliente objeto2 = new Cliente();
        if (objeto2.ping())
            objeto2.create();


        Conductor objeto3 = new Conductor();
        objeto3.update();
        System.out.println(objeto3);


        Usuario[] arreglo = new Usuario[3];
        arreglo[0] = objeto2;
        arreglo[1] = objeto3;

        Viaje viaje1 = new Viaje();
        if (viaje1.ping())
            viaje1.delete();

        System.out.println("Atributo estatico del OBJETO: " + viaje1.DURACIONMAXIMA);

        // Viaje.DURACIONMAXIMA = 400; // Se necesita quitar final para que funcione
        System.out.println("Atributo estatico de la CLASE: " + Viaje.DURACIONMAXIMA);

        String mensaje = Viaje.bienvenida();
        System.out.println(mensaje);

        System.out.println(Viaje.top10Viajes());
    }
}
