// extends SuperClase/Padre-Madre, cliente es un usuario es un hijo de usuario, heredo todo lo de el toString
public class Cliente extends Usuario{
    // Atributo
    private int plan ; // 0=Gratis, 1=Bronce, 2=Plata, 3=Oro
    private double saldo;


    // Metodo
    public Cliente(){
        this.setNombre("algo");
        this.atributoPublico = "x";
        this.plan=0;
        this.saldo=0;
    }

    public int getPlan() {
        return plan;
    }

    public void setPlan(int plan) {
        this.plan = plan;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void nuevoMetodo(){
        //
    }

    public String getNombreCOmpleto(int numero) {
        return "algo";
    }

    //
    public boolean altaEnBBDD(String cadenaDeConexion) {
        // Conectar usuando la cadena de conexion
        // Si se pudo conectar entonces ejecuta un INSERT INTO tablaCLientes ...
        // Dependiendo detectar
        return true;
    }

    public boolean altaEnBBDD(){
        // Usando un cadena de conexion fija/constante, hace el registro en la base de datos (ISERT)
        return true;
    }

    // Implementacion de los metodos del ICrud para completar la clase Cliente
    // Metodos de interfaz ICrud
    @Override
    public boolean create(){
        //INSERT a la tablaClientes
        return this.altaEnBBDD();
    }

    @Override
    public void read(){
        // SELECT c1,c2 ....FROM tablaClientes

    }

    @Override
    public boolean update() {
        // UPDATE a tablaClientes
        return false;
    }

    @Override
    public boolean delete() {
        // DELETE a tablaClientes
        return false;
    }

    @Override
    public String toString() {
        // this.toString() // Esto genera recursividad

        return "Cliente{" +
                "plan=" + this.plan +
                ", saldo=" + this.saldo +
                '}' + super.toString(); // Manda a llamar al toString del padre que es de usuario
    }
}
