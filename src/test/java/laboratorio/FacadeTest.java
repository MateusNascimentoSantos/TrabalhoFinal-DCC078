package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FacadeTest {

    Projeto projeto;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
    }

    @Test
    void deveRegistrarAEtapaMontandoACadeiaSozinha() {
        Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
        aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));

        LaboratorioFacade.registrarEtapa(aspiracao);

        assertEquals(1, projeto.getNOocitos());
    }

    @Test
    void naoDeveRegistrarQuandoACadeiaBarra() {
        try {
            projeto.encerrar();
            Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
            aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));

            LaboratorioFacade.registrarEtapa(aspiracao);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Projeto encerrado", e.getMessage());
        }
    }
}
