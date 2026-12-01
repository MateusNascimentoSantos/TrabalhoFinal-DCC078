package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidacaoTest {

    Projeto projeto;
    Validacao cadeia;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
        cadeia = new ValidacaoProjetoAtivo();
        cadeia.setProxima(new ValidacaoLaudoDoadora());
    }

    @Test
    void deveDeixarPassarQuandoEstaTudoCerto() {
        Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
        aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));
        aspiracao.setValidacao(cadeia);

        aspiracao.executar();

        assertEquals(1, projeto.getNOocitos());
    }

    @Test
    void naoDevePassarComProjetoEncerrado() {
        try {
            projeto.encerrar();
            Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
            aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));
            aspiracao.setValidacao(cadeia);

            aspiracao.executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Projeto encerrado", e.getMessage());
        }
    }

    @Test
    void naoDevePassarComLaudoVencido() {
        try {
            projeto.getDoadora().setLaudo(new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 0)));
            Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
            aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));
            aspiracao.setValidacao(cadeia);

            aspiracao.executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Laudo da doadora invalido", e.getMessage());
        }
    }
}
