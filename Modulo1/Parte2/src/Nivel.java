public enum Nivel {
    // Posibles valores de los diferentes niveles (entre parentesis siempre tendra el valor de los atributos)
    GRATUITO(0,0, 0.01),
    BRONCE(100,1, 0.03),
    PLATA(200,2, 0.05),
    ORO(300,5,0.1);

    // Atributos del nivel (Siempre privado)
    private int precio; // El pago mensual para cada nivel
    private int viajesGratis; // al mes
    private double descuento;

    //Constructor (que siempre recibira un valor para cada atributo)
    Nivel(int nuevoPrecio, int nuevoVG, double nuevoDescuento){
        this.precio = nuevoPrecio;
        this.viajesGratis = nuevoVG;
        this.descuento = nuevoDescuento;
    }

    // ¿ Las enumeraciones tienen toString() ?

    public int getPrecio(){
        return this.precio;
    }
    public int getViajesGratis(){
        return this.viajesGratis;
    }
    public double nuevoDescuento(){
        return this.descuento;
    }

    public void setPrecio(int precio){
        this.precio = precio;
    }
}
