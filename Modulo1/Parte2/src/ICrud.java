public interface ICrud {
    // Atributos (Tienen que estar static y final)
    public static final int TIEMPOMAXIMO=100; // 100 milisegundos

    // Metodos abstractos
    public abstract boolean create();
    public abstract void read();
    public abstract boolean update();
    public abstract boolean delete();

    // Metodos default (metodos con cuerpo)
    default boolean ping() {
        // Intentar ver si responde un servidor (BBDD)
        // Hace un ping al servidor y dependiendo de eso responde con un boolean
        // dependiendo de si se tardo mas que el tiempo permitido
        boolean resultado = true;
        int tiempoUtilizado = 10; // tiempo de respuesta del ping
        if (tiempoUtilizado <= TIEMPOMAXIMO) {
            return true;
        } else {
            resultado = false;
        }
        return resultado;
    }
}
