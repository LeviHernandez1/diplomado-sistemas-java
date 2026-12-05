import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ExpresionesLambda {
    public static void main(String[] args) {
        System.out.println("*** Expresiones Lambsa ***");

        System.out.println("** Predicate (predicado)");
        // Evalua la entrada y regresa un boolean
        // Predicate<T> --> boolean
        // Punto de entrada: boolean test (T entrada)

        // Definicion de un predicado (Predicate)
        Predicate<Integer> esMayorDeEdad = edad -> edad >= 18;
        Predicate<Double> aprobado = (calificacion) -> {
            boolean resultado;
            resultado = (calificacion >= 6 && calificacion <= 10);
            return resultado;
        };

        Predicate<Integer> esPar = n -> n % 2 == 0;
        Predicate<Cliente> clienteValido = c -> c.getEdad() >= 18;

        // Uso/ejecucion del predicado
        boolean valorBoolean = esMayorDeEdad.test(60);
        System.out.println("\t"+valorBoolean);
        System.out.println("\t"+aprobado.test(6.7));
        System.out.println("\t"+aprobado.test(3.2));

        System.out.println("\t"+esPar.test(11));
        System.out.println("\t"+esPar.test(12));

        Cliente cliente1 = new Cliente();
        cliente1.setEdad(34);
        System.out.println("\t"+clienteValido.test(cliente1));

        System.out.println("\n ** Function (funcion)");
        Function<Number, String> numeroAtexto = n -> "Numero "+n;

        System.out.println("\t"+numeroAtexto.apply(34));
        System.out.println("\t"+numeroAtexto.apply(34.8));

        Function<String, String> limpia = s -> s.trim().toUpperCase().replace("<","-");

        System.out.println("\t"+limpia.apply(" UNAM"));
        System.out.println("\t"+limpia.apply("uNAM"));
        System.out.println("\t"+limpia.apply("     <font> uNaM<< "));

        System.out.println("\n** Consumer");
        Consumer<String> imprime = valor -> System.out.println(valor);
        imprime.accept("Hola Mundo");
        imprime.accept(limpia.apply("   u   NAM ."));

        Consumer<Boolean> cambia = valor -> {
            System.out.println("\t Valor inicial; " + valor);
            valor = !valor;
            System.out.println("\t Valor = " + valor);
        };
        valorBoolean = true;
        cambia.accept(valorBoolean);
        // Camnio el valor de valorBoolean

        System.out.println("\n** Supplier");
        Supplier<Double> numeroAleatorio = () -> Math.random()*100;
        System.out.println("\t" + numeroAleatorio.get());
    }
}
