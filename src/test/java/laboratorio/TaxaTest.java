package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaxaTest {

    Projeto projeto;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
        projeto.somarOocitos(16, 12);
        projeto.somarEmbrioes(3);
    }

    @Test
    void deveCalcularATaxaDeOocitosViaveis() {
        Taxa taxa = new TaxaOocitosViaveis();

        assertEquals(0.75f, taxa.calcular(projeto));
        assertEquals("Taxa de oocitos viaveis", taxa.getNome());
    }

    @Test
    void deveCalcularATaxaDeConversaoEmEmbrioes() {
        Taxa taxa = new TaxaConversaoEmEmbrioes();

        assertEquals(0.25f, taxa.calcular(projeto));
        assertEquals("Taxa de conversao em embrioes", taxa.getNome());
    }

    @Test
    void deveRetornarZeroQuandoNaoHouveAspiracao() {
        Projeto vazio = new Projeto(projeto.getCliente(), projeto.getDoadora());

        assertEquals(0.0f, new TaxaOocitosViaveis().calcular(vazio));
        assertEquals(0.0f, new TaxaConversaoEmEmbrioes().calcular(vazio));
    }
}
