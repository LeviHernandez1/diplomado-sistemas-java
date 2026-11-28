public final class Conductor extends Usuario{ // Sera ina clase que no podra cambiar por ortras clases hijas con el final
    // atributo
    private String licencia;


    // Metodos

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    // Metodos de interfaz ICrud
    @Override
    public boolean create(){
        //INSERT a la tablaConductor
        return this.altaEnBBDD();
    }

    @Override
    public void read(){
        // SELECT c1,c2 ....FROM tablaConductor

    }

    @Override
    public boolean update() {
        // UPDATE a tablaConductor
        return false;
    }

    @Override
    public boolean delete() {
        // DELETE a tablaConductor
        return false;
    }

    // Sobreescribir edad ya que al traer la regla de Usuario de 18 tenemos que usar super.
    @Override
    public void setEdad (double nuevaEdad) {
        if (nuevaEdad >= 25) // Edad Valida
            super.setEdad(nuevaEdad); // Recursividad
        else // Edad invalida
            super.setEdad(25);
    }

    @Override
    public boolean altaEnBBDD(){
        // hace el INSERT en la tabla tableChoferes
        return false;
    }

    @Override
    public String toString() {
        return "Conductor{" +
                "licencia='" + getLicencia() + '\'' +
                '}' + super.toString();
    }
}
