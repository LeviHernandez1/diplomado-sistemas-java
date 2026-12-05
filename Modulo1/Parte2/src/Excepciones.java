import java.util.InputMismatchException;
import java.util.Scanner; // 1

public class Excepciones {
    public static void metodo (int numero) throws ArithmeticException {
        if (numero == 4) {
            MiExcepcion nuevaExcepcion = new MiExcepcion("entrada del constructor");
            throw nuevaExcepcion;
        }
        System.out.println("Numero recibido: " + numero);
    }
    public static void main(String[] args) {
        System.out.println("Manejo de excepciones");
        Scanner teclado = new Scanner(System.in);
        int numero = 0;
        //double[] numeros = new double[10];
        double[] numeros = {1.0,2.5,3,4,5,6.3,7.8,8,9.1,0};

        System.out.println("Dame un numero entero: ");
        try {
            numero = teclado.nextInt(); // Puede generar una InputMismatchException
            /* if (numero == 0) System.out.println(" NO se puede dividir por cero");
            else
                if (numero >= 0 && numero <= 7)
            // ... */

            System.out.println("1000/" + numero + " = " + (1000 / numero)); // Puede generar ArithmeticException
            System.out.println("numeros[" + numero +"] = " + numeros[numero]);

            // Disparo de excepciones programada por nosotros
            if (numero == 6){
                ArithmeticException nuevoExcepcion = new ArithmeticException();
                throw nuevoExcepcion; // lnza o dispara la excepcion
            }
            // Lanzar MiExcepcion
            if (numero == 5){
                MiExcepcion nuevaExcepcion = new  MiExcepcion("Y este mensaje");
                throw nuevaExcepcion;
            }
            metodo (numero);

            System.out.println("Esta es la ultima linea del try");
        }
        catch (InputMismatchException e) {
            System.out.println("Solo se permiten ingresar valores enteros, intenta de nuevo.");
        }
        catch (ArithmeticException e) {
            System.out.println(" No puedo hacer la divicion del 1000/" + numero);
            System.out.println("Intenta con otro valor");
        }
        /*catch (Exception e) { // Se agrega el general al final donde cache todos los que no se contemplen para que entre aca
            System.out.println("Error 2763dc, intentalo mas tarde");
            System.out.println(e.getMessage());
        }*/
        finally{
            System.out.println("¿Cuando se ejecuta este codigo?"); // Se ejecuta siempre
        }

        ///

        System.out.println("\nPrueva de IllegalArgumentException");
        Cliente nuevoCliente = new Cliente();
        System.out.println(nuevoCliente);
        nuevoCliente.setEdad(30);
        System.out.println(nuevoCliente);
        try {
            nuevoCliente.setEdad(11);
            System.out.println(nuevoCliente);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Aqui continuamos con el programa ...");
    }
}
