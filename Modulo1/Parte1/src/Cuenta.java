public class Cuenta {

    // Atributos (saldo, numero de cuenta, cuentahabiente, fecha de apertura, monto de operacion, tipo, ...)
    private double saldo;
    private int numero; // Numero de cuenta
    private String cuentaHabiente;


    // Metodos

    // Constructores
    public Cuenta() {
        this.cuentaHabiente = "Por definir";
        this.numero = 0;
        this.saldo = 0;
    }

    public Cuenta(int numeroCuenta) {
        this(); // Referencia al constructor cuenta Cuenta()
        // Simulamos ir a la BBDD para obtener los datos de la cuenta de entrada
        switch (numeroCuenta) {
            case 123: // Alejandro
                this.numero = 123;
                this.cuentaHabiente = "Alejandro";
                this.saldo = 100;
                break;
            case 456: // Cesar
                this.numero = 456;
                this.cuentaHabiente = "Cesar";
                this.saldo = 200;
                break;
            case 789: // Elena
                this.numero = 789;
                this.cuentaHabiente = "Elena";
                this.saldo = 300;
                break;
            default: // Si se deja el default ya no trairia en ese caso lo que por definicion declaramos en el contructor con el this
                this.numero = -1;
                this.saldo = 0;
                this.cuentaHabiente = "No encontrado";
        }
    }

    // Metodos set y get (setters y getters o metodos accesores)

    public String getCuentaHabiente() { // Permite ver el contenido de lo que se tiene en la variable
        return this.cuentaHabiente.toUpperCase();
    }

    public void setCuentaHabiente(String cuentaHabiente) {
        if (cuentaHabiente.length() >=3)
            // atributo = variable
            this.cuentaHabiente = cuentaHabiente;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        // Los numeros de cuenta deben ser valores mayores a cero
        if (numero > 0 ) // numero valido
            this.numero = numero;
        else {
            System.out.println("Numero Invalido");
            this.numero = 0;
        }
    }

    public double getSaldo() {
        return this.saldo;
    }

    // Por regla de negocio no se implementara el seter para la variable saldo
    // ya que en ningun sistema bancario permitiria cambiar el dato de saldo solo consultarlo
    /*
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
     */

    // Depositos, Retiros y Transferencias
    public int depositar (double montoAdepositar) {
        if (montoAdepositar > 0) {
            // Operaciones de nal BBDD y luego ...
            this.saldo += montoAdepositar;
            return 1; // 1 es OK
        } else {
            return -1; // -1 es Monto No valido
        }
    }

    public int retirar (double montoAretirar) {
        int codigo = 0;
        // El monto a retirar sabe ser > 0
        // Debe tener saldo suficiente
        // Multiplos de 100
        if (montoAretirar > 0) { //Ok
            if (this.saldo >= montoAretirar) { //Ok. Saldo suficiente
                if ((montoAretirar%100) == 0) {
                    // Operaciones en la bbdd y luego ...
                    this.saldo -= montoAretirar;
                    codigo = 1; } // Ok operacion realizada
                else {
                    codigo = -22; // No es multiplo de 100
                }
            }
            else {
                codigo = -55; // Saldo insuficiente
            }
        } else {
            codigo = -1; // Monto invalido
        }
        return codigo;
    }

    public int transferir (double montoAtransferir, Cuenta destino) {
        // Monto: montoAtransferir
        // Destino: objeto destino
        // Origen: this

        int codigo = 0;
        codigo = this.retirar (montoAtransferir);
        if (codigo == 1) {
            codigo = destino.depositar (montoAtransferir);
            if (codigo == 1) {
                // Todo OK
                codigo = 100;
            } else {
                this.depositar(montoAtransferir); // Regresamos el dinero retirado
                //codigo = -100 + codigo; // -100 + (-1)
            }
        }
        return codigo;
    }

    // toString
    @Override
    public String toString(){
        //String resultado = "Cuenta bancaria " + this.numero + " de " + this.cuentaHabiente + " con $" + this.saldo;
        String resultado = "Cuenta bancaria " + this.getNumero() + " de " + this.getCuentaHabiente() + " con $" + this.saldo;

        return  resultado;
    }
}
