package padroesestruturais.composite;

public class PlanoTeste {

    private ItemTeste programa;

    public void setPrograma(ItemTeste programa) {
        this.programa = programa;
    }

    public String getPrograma() {
        if (this.programa == null) {
            throw new NullPointerException("Plano de teste sem programa");
        }
        return this.programa.getDetalhes();
    }
}
