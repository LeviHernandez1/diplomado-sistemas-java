enum Tamano {CHICO, MEDIANO, GRANDE}
public class Enumeraciones {
    public static void main(String[] args) {
        System.out.println("Enumeraciones");
        Tamano t1 = Tamano.GRANDE;
        System.out.println("t1 = " + t1);
        
        t1 = Tamano.MEDIANO;
        System.out.println("t1 = " + t1);

        // Enum que lo traemos de Nivel.java
        Nivel n1 = Nivel.PLATA;
        System.out.println("\nn1 = " + n1 + " $" + n1.getPrecio());
        n1.setPrecio(350); // Alteramos el valor gracias al set, si lo quitamos sera inmodificable.
        System.out.println("\nn1 = " + n1 + " $" + n1.getPrecio());

    }
}
