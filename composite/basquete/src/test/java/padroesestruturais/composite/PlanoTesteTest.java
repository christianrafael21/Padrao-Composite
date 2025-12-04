package padroesestruturais.composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlanoTesteTest {

    @Test
    void deveRetornarProgramaPlanoTeste() {
        Categoria categoria1 = new Categoria("Testes Físicos");

        Categoria categoria2 = new Categoria("Testes Técnicos");
        Exercicio exercicio21 = new Exercicio("Arremesso de 3 pontos", 20);
        categoria2.addItem(exercicio21);

        Categoria categoria3 = new Categoria("Testes de Habilidade");
        Exercicio exercicio31 = new Exercicio("Drible em cone", 15);
        Exercicio exercicio32 = new Exercicio("Bandeja com defensor", 10);
        categoria3.addItem(exercicio31);
        categoria3.addItem(exercicio32);

        Categoria programa = new Categoria("Testes de Basquete");
        programa.addItem(categoria1);
        programa.addItem(categoria2);
        programa.addItem(categoria3);

        PlanoTeste planoTeste = new PlanoTeste();
        planoTeste.setPrograma(programa);

        assertEquals("Categoria: Testes de Basquete\n" +
                "Categoria: Testes Físicos\n" +
                "Categoria: Testes Técnicos\n" +
                "Exercício: Arremesso de 3 pontos - repetições: 20\n" +
                "Categoria: Testes de Habilidade\n" +
                "Exercício: Drible em cone - repetições: 15\n" +
                "Exercício: Bandeja com defensor - repetições: 10\n", planoTeste.getPrograma());
    }

    @Test
    void deveRetornarExcecaoPlanoTesteSemPrograma() {
        try {
            PlanoTeste planoTeste = new PlanoTeste();
            planoTeste.getPrograma();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Plano de teste sem programa", e.getMessage());
        }
    }
}
