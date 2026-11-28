public class Viaje implements ICrud{
    public static final int DURACIONMAXIMA = 200; // En minutos

    // Atributos
    private String fechaViaje;
    private double precio;
    private double duracionMinutos;
    private String origen;
    private String destino;
    // Atributos con clase Usuario y conductor
    private Cliente cliente;
    private Conductor chofer;

    // Metodos

    // Construnctor(es), setters, getters, tosString

    public static String bienvenida(){
        return "Bienvenido al servicio de taxis de aplicacion de UNAM. Puede realizar viajes";
    }

    public static String top10Viajes() {
        // Haga un SELECT TOP 10 FROM tablaViajes ORDER BY precio DESC
        return "ORIGEN          DESTINO         FECHA           PRECIO\n" + "Zocalo\t\tBellas Artes\t\t5/enero\t\t$1,000 \n" +
                "Polanco\t\tBellas Artes\t\t15/enero\t\t$900";
    }

    public boolean altaEnBBDD() {
        // Se registra el viaje en t_viaje y t_detalle_viaje
        return true;
    }

    // Metodos de interfaz ICrud
    @Override
    public boolean create(){
        return this.altaEnBBDD();
    }

    @Override
    public void read(){
        // SELECT c1,c2 ....FROM

    }

    @Override
    public boolean update() {
        // UPDATE
        return false;
    }

    @Override
    public boolean delete() {
        // DELETE
        return false;
    }
}
