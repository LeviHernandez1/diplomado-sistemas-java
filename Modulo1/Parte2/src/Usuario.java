import java.util.Objects;

public abstract class Usuario implements ICrud{ // public class Usuario extends Object
    // Si una clase es abstract entonces ya no la puedo instanciar (no se puede hacer un new Usuario...)
    // Atributos
    // nombre, contraseña, correo, tipoUsuario, contraseña, nombreCompleto
    private String nombre;
    private String contrasena;
    private String correo;
    private int tipoUsuario;
    private double edad;
    private String nombreCompleto;
    private boolean activo;
    public String atributoPublico;

    // Metodos

    /// Construnctor(es)
    public Usuario(){ // Se ejecutara al hacer un usuario x al hacer un Usuario x = new Usuario()
        this.nombre = "";
        this.contrasena = "";
        this.correo = "";
        this.tipoUsuario = 0;
        this.nombreCompleto = "";
        this.activo = false;
    }

    public Usuario(String user){ // Se ejecutara al hacer un usuario x al hacer un Usuario x = new Usuario()
        this.setNombre(user);
        this.contrasena = "xxx";
        this.correo = "yyy";
        this.tipoUsuario = 1;
        this.edad = 32;
        this.nombreCompleto = "aaaa";
        this.activo = true;
    }

    /// get y set
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return this.contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return this.correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getTipoUsuario() {
        return this.tipoUsuario;
    }

    public void setTipoUsuario(int tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public double getEdad() {
        return this.edad;
    }

    public void setEdad(double edad) {
        if (edad >= 18)
            this.edad = edad; // Edad valida
        else {
            IllegalArgumentException nuevaExcepcion = new IllegalArgumentException("Solo mayores de eddad");
            throw nuevaExcepcion;
        }
    }

    public final String getNombreCompleto() { // Es inmutable final por lo que cualquier cosa aqui no se permite ser sobreescrito en los hijos
        return this.nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public boolean isActivo() {
        return this.activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Metodos abstractos
    public abstract boolean altaEnBBDD(); // Las SubClases tiene que definir/completar el metodo
    //public abstract boolean cambiaEnBBDD();
    //public abstract boolean eliminaEnBBDD();
    //public abstract boolean leeEnBBDD();

    /// toString
    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + this.nombre + '\'' +
                ", correo='" + this.correo + '\'' +
                ", tipoUsuario=" + this.tipoUsuario +
                ", activo=" + this.activo +
                ", " + this.getEdad() + " años " +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Double.compare(getEdad(), usuario.getEdad()) == 0 && Objects.equals(getCorreo(), usuario.getCorreo()) && Objects.equals(getNombreCompleto(), usuario.getNombreCompleto());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCorreo(), getEdad(), getNombreCompleto());
    }
}
