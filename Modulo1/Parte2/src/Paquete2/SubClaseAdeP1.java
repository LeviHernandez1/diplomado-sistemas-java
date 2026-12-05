package Paquete2;

import Paquete1.ClaseA;

public class SubClaseAdeP1 extends ClaseA {
    public void metodo() {
        // Acceso a lo publico
        this.publico = 1;
        metodoProtegido();

        // Acceso a lo privado
        //this.privado = 2; // No
        //this.metodoPrivado(); // No

        // Acceso a lo protegido
        this.protegido = 3;
        metodoProtegido();
    }
}
