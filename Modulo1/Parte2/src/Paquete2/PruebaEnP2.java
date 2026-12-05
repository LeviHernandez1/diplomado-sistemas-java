package Paquete2;

import Paquete1.ClaseA;
import Paquete1.SubClaseA;

public class PruebaEnP2 {
    public static void main(String[] args) {
        System.out.println("Prueba en primer paquete");
        ClaseA objeto1 = new ClaseA();
        SubClaseA objeto2 = new SubClaseA();

        // Objeto 1 con sus accesos
        objeto1.publico = 11;
        objeto1.metodoPublico();

        // objeto1.privado = 22; // No
        // objeto1.metodoPrivado(); // No

        // objeto1.protegido = 33; // No
        // objeto1.metodoProtegido(); // No

        // Objeto 2 con sus accesos
        objeto2.publico = 11;
        objeto2.metodoPublico();

        // objeto2.privado = 22; // No
        // objeto2.metodoPrivado();// No

        // objeto2.protegido = 33; // No
        // objeto2.metodoProtegido(); // No
    }
}
