package padroesestruturais.composite;

public class Exercicio extends ItemTeste {

    private int repeticoes;

    public Exercicio(String descricao, int repeticoes) {
        super(descricao);
        this.repeticoes = repeticoes;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public String getDetalhes() {
        return "Exercício: " + this.getDescricao() + " - repetições: " + this.repeticoes + "\n";
    }

}
