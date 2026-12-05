public class ClaseGenerica<TipoGenerico, OtroTipo> {

    // Atributos
    public int aEntero;
    public TipoGenerico aGenerico;
    public OtroTipo aGenerico2;

    //Metodos

    public void imprime (){
        for (int i=0; i<=this.aEntero;i++){
            System.out.println(this.aGenerico);
        }
    }

    public boolean compara(TipoGenerico otroObjeto){
        return aGenerico.equals(otroObjeto);
    }
}
