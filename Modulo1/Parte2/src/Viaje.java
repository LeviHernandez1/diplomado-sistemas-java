public class Viaje implements ICrud{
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
