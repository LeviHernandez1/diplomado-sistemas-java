public class Automovil {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    private boolean disponible;

    // Construnctores que se tendran por defecto
    public Automovil() {
        this.marca = "Sin marca asignada";
        this.modelo = "Por definir el modelo";
        this.anio = 2000;
        this.precio = 100_000;
        this.disponible = false;
    }

    // Construnctor con los atributos que estan es el orden
    public Automovil(String marca, String modelo, int anio, double precio, boolean disponible) {
        this();
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setPrecio(precio);
        setDisponible(disponible);
    }

    // Metodos get y set

    // Metodos de Marca
    public String getMarca() {
        return this.marca;
    }
    public void setMarca(String marca) {
        if (marca != null && !marca.equals("")) {
            this.marca = marca;
        }
    }

    // Metodos de Modelo
    public String getModelo() {
        return this.modelo;
    }
    public void setModelo(String modelo) {
        if (modelo != null && !modelo.equals("")){
            this.modelo = modelo;
        }
    }

    // Metodos de año
    // El año se solicita con que debe ser del siglo actual
    // Pero como limite yo establecere el año 2200
    public int getAnio() {
        return this.anio;
    }
    public void setAnio(int anio) {
        if (anio > 2000 && anio <= 2100) {
            this.anio = anio;
        }
    }

    // Metodos de precio
    // El precio se solicita con un costo minimo de 100_000
    public double getPrecio() {
        return this.precio;
    }
    public void setPrecio(double precio) {
        if (precio >= 100_000){
            this.precio = precio;
        }
    }

    // Metodos de disponible
    public boolean getDisponible() {
        return this.disponible;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Disponibilidad con la condicion
    public String estaDisponible(int si){
        String resultado;
        if (this.disponible && si > 0){
            resultado = "Disponible";
        } else {
            resultado = "No disponible";
        }
        return resultado;
    }

    // Descuento porcentual sobre el precio
    public void aplicaDescuento(int porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            this.precio = this.precio - (this.precio * porcentaje / 100.0);
        }
    }

    // Mostrar datos y disponibilidad
    @Override
    public String toString() {
        String texto = "Marca " + this.marca + "\t"
                + ", Modelo " + this.modelo + "\t"
                + ", Año " + this.anio + "\t"
                + " " + this.precio + "\t"
                + " " + estaDisponible(0);
        return texto;
    }
}
