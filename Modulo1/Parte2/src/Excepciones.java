import java.util.InputMismatchException;
import java.util.Scanner; // 1

public class Excepciones {
    public static void main(String[] args) {
        System.out.println("Manejo de excepciones");
        Scanner teclado = new Scanner(System.in);
        int numero = 0;
        //double[] numeros = new double[10];
        double[] numeros = {1.0,2.5,3,4,5,6.3,7.8,8,9.1,0};

        System.out.println("Dame un numero entero: ");
        try {
            numero = teclado.nextInt(); // Puede generar una InputMismatchException
            if (numero == 0) System.out.println(" NO se puede dividir por cero");
            else
                if (numero >= 0 && numero <= 7)
            // ...

            System.out.println("1000/" + numero + " = " + (100 / numero)); // Puede generar ArithmeticException
            System.out.println("numeros[" + numero +"] = " + numeros[numero]);
        }
        catch (InputMismatchException e) {
            System.out.println("Solo se permiten ingresar valores enteros, intenta de nuevo.");
        }
        catch (ArithmeticException e) {
            System.out.println(" No puedo hacer la divicion del 1000/" + numero);
            System.out.println("Intenta con otro valor");
        }
        catch (Exception e) { // Se agrega el general al final donde cache todos los que no se contemplen para que entre aca
            System.out.println("Error 2763dc, intentalo mas tarde");
            System.out.println(e.getMessage());
        }

        System.out.println("Aqui continuamos con el programa ...");
    }
}
