import java.util.ArrayList;
import java.util.Arrays;

public class LambdaConColecciones {
    public static void main(String[] args) {
        System.out.println("Uso de lambda con Colecciones");

        ArrayList<Integer> numeros = new  ArrayList<>(Arrays.asList(0,1,1,2,3,5,8,13,21,34,55,89));
        System.out.println("numeros = " + numeros);

        numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .forEach(x -> System.out.println(x));
    }
}
