public interface ICrud {
    public abstract boolean create();
    public abstract void read();
    public abstract boolean update();
    public abstract boolean delete();

    default boolean ping() {
        // Intentar ver si responde un servidor (BBDD)
        // Hace un ping al servidor y dependiendo de eso responde con un boolean
        return true;
    }
}
