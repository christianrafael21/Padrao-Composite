package padroesestruturais.composite;

import java.util.ArrayList;
import java.util.List;

public class Categoria extends ItemTeste {

    private List<ItemTeste> itens;

    public Categoria(String descricao) {
        super(descricao);
        this.itens = new ArrayList<ItemTeste>();
    }

    public void addItem(ItemTeste item) {
        this.itens.add(item);
    }

    public String getDetalhes() {
        String saida = "";
        saida = "Categoria: " + this.getDescricao() + "\n";
        for (ItemTeste item : itens) {
            saida += item.getDetalhes();
        }
        return saida;
    }
}
