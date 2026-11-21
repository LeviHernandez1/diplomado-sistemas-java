public class Casa {
    // Atributos (descriptores->variables)
    double supenticie;
    double precio;
    String direccion;
    int recamaras;
    int banos;
    int mediosBanos;
    boolean jardin;
    String color;

    // Metodos (comportamiento/interfaz->funciones y procedimientos)
    // Constructores
    public Casa(){ // Se ejecuta al hacer un Casa objeto = new Casa();
        this.supenticie = 100;
        this.precio = 100_000;
        this.direccion = "Desconocida";
        this.recamaras = 1;
        this.banos = 1;
        this.mediosBanos = 0;
        this.jardin = false;
        this.color = "Blanco";
    }

    // Sobrecarga
    public Casa(char tipo) { // Se ejecutara al hacer un Casa objeto = new Casa (caracter);
        this(); // Equivale a llamar al constructor Sin valores de entrada, es decir, Casa()
        switch (tipo) {
            case 'A':
                this.supenticie = 200;
                this.precio = 200_000;
                this.recamaras = 2;
                this.color = "Negro";
                break;
            case 'B':
                this.supenticie = 300;
                this.precio = 300_000;
                this.recamaras = 3;
                this.color = "Azul";
                break;
        }

    }
    public Casa (int id) { // Casa objeto = new Casa (número)
        // Con el ID, lo buscamos en la bbdd y traemos sus caracteristicas
        this();

    }

    public void imprime(){
        // objeto.atributo
        System.out.println("Casa de color " + this.color + ", de $ " + this.precio);
    }
    public double precioDeVenta() {
        return this.precio * 1.48;
    }
}
