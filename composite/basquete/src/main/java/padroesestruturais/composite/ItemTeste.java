package padroesestruturais.composite;

public abstract class ItemTeste {

    private String descricao;

    public ItemTeste(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public abstract String getDetalhes();
}
