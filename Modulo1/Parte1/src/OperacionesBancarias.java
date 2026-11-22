public class OperacionesBancarias {
    public static void main(String[] args) {
        System.out.println("Simulacion de operaciones bancarias");

        Cuenta cuentaA = new Cuenta(123);
        Cuenta cuentaC = new Cuenta(456);
        Cuenta cuentaX = new Cuenta(999);
        cuentaX.setCuentaHabiente("Levi");
        cuentaX.setNumero(987);
        // cuentaX.setSaldo(111);

        System.out.println("Titular " + cuentaX.getCuentaHabiente());
        System.out.println("Numero " + cuentaX.getNumero());

        /*cuentaA.saldo = 1_000_000;
        cuentaC.saldo = -678;
        cuentaX.numero = -1231;*/

        System.out.println(cuentaA); // cuentaA.toString()
        System.out.println(cuentaC);
        System.out.println(cuentaX);

        // Deposito a una cuenta
        System.out.println(" -> Depositar *****************" );
        double monto = -111;
        System.out.println("Depositar " + monto + " a la cuenta de Alejandro");
        // Deposito
        int resultado = cuentaA.depositar(monto);
        if (resultado == 1) {
            System.out.println("Deposito realizado");
            System.out.println(cuentaA);
        } else {
            System.out.println("Codigo F5432, contacte con el administrador");
        }

        // Retiro de una cuenta
        System.out.println(" -> Retirar *****************" );
        monto = 11;
        System.out.println("Retirar " + monto + " a la cuenta de Alejandro");
        resultado = cuentaA.retirar(monto);
        if (resultado == 1) {
            System.out.println("Transaccion realizada");
            System.out.println(cuentaA);
        }
        else {
            System.out.println("Error " + resultado + " en la transaccion");
        }

        // Transferir
        System.out.println(" -> Transferir *****************" );
        monto = 50;
        System.out.println("Transferir " + monto + " de la cuenta de Alejandro a la cuenta de Cesar");
        resultado = cuentaA.transferir(monto, cuentaC );
        if (resultado > 0) {
            System.out.println("Todo OK");
            System.out.println(cuentaA);
            System.out.println(cuentaC);
        }
        else {
            System.out.println("Error " + resultado + " en la transaccion");
        }
    }
}
