///  Practica 2 carrito de compras
/// Realizo: Levi Marin Hernandez
public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int existencia;

    // Metodos
    // Constructores
    public Producto() {
        this.setCodigo ("");
        this.setNombre ("Desconocido");
        this.setPrecio (0.0);
        this.setExistencia (0);
    }

    public Producto(String codigo){
        this();
        switch (codigo) {
            case "1":
                this.codigo = codigo;
                this.nombre = "Cuaderno";
                this.precio = 50.0;
                break;
            case "3":
                this.codigo = codigo;
                this.nombre = "Pluma";
                this.precio = 13.0;
                break;
            case "5":
                this.codigo = codigo;
                this.nombre = "Regla";
                this.precio = 16.50;
                break;
            case "8":
                this.codigo = codigo;
                this.nombre = "Goma";
                this.precio = 7.0;
                break;
            case "9":
                this.codigo = codigo;
                this.nombre = "Lápiz";
                this.precio = 7.50;
                break;
            case "11":
                this.codigo = codigo;
                this.nombre = "Carpeta";
                this.precio = 126.0;
                break;
            case "22":
                this.codigo = codigo;
                this.nombre = "Tinta";
                this.precio = 554.0;
                break;
            case "99":
                this.codigo = codigo;
                this.nombre = "Sobres";
                this.precio = 32.0;
                break;
            case "123":
                this.codigo = codigo;
                this.nombre = "Folder";
                this.precio = 5.0;
                break;
        }
    }
    public boolean existe() {
        boolean valido = !"Desconocido".equals(this.nombre);
        return valido;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getExistencia() {
        return this.existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    @Override
    public String toString() {
        String descripcion = getNombre() + " ($ " + getPrecio() + " )";
        return descripcion;
    }
}

