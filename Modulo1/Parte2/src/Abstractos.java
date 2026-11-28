public class Abstractos {
    public static void main(String[] args) {
        System.out.println("Prueba del concepto de abstract");
        // Usuario objeto1
        Cliente objeto2 = new Cliente();

        Conductor objeto3 = new Conductor();
        System.out.println(objeto3);



        Usuario[] arreglo = new Usuario[3];
        arreglo[0] = objeto2;
        arreglo[1] = objeto3;

        Viaje viaje1 = new Viaje();
    }
}
