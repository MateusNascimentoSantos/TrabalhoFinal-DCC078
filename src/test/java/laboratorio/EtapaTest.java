package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EtapaTest {

    Projeto projeto;
    MachoReprodutor pai;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
        pai = new MachoReprodutor("Trovao do Vale", "Quarto de Milha");
    }

    @Test
    void deveRegistrarAspiracaoESomarOocitosNoProjeto() {
        Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
        for (int i = 0; i < 12; i++) {
            aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));
        }
        for (int i = 0; i < 4; i++) {
            aspiracao.addOocito(new Oocito(projeto.getDoadora(), false));
        }

        aspiracao.executar();

        assertEquals(16, projeto.getNOocitos());
        assertEquals(12, projeto.getNOocitosViaveis());
    }

    @Test
    void naoDeveRegistrarAspiracaoSemOocitos() {
        try {
            new Aspiracao(projeto, "10/03/2026").executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Aspiracao sem oocitos", e.getMessage());
        }
    }

    @Test
    void naoDeveRegistrarEtapaSemData() {
        try {
            new Aspiracao(projeto, null).executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Data invalida", e.getMessage());
        }
    }

    @Test
    void deveCalcularARacaDoEmbriaoNaFIV() {
        FIV fiv = new FIV(projeto, "11/03/2026", pai, 12);

        Embriao embriao = fiv.acasalamento();

        assertEquals("Quarto de Milha", embriao.getRaca());
        assertEquals("Indefinido", embriao.getSexo());
    }

    @Test
    void deveRetornarMesticoQuandoAsRacasSaoDiferentes() {
        FIV fiv = new FIV(projeto, "11/03/2026", new MachoReprodutor("Sultao", "Mangalarga"), 12);

        Embriao embriao = fiv.acasalamento();

        assertEquals("Mestico", embriao.getRaca());
    }

    @Test
    void deveSomarOsEmbrioesDaFIVNoProjeto() {
        FIV fiv = new FIV(projeto, "11/03/2026", pai, 12);
        fiv.acasalamento();
        fiv.acasalamento();
        fiv.acasalamento();

        fiv.executar();

        assertEquals(3, projeto.getNEmbrioes());
    }

    @Test
    void deveEstornarAAspiracaoDevolvendoOsContadores() {
        Aspiracao aspiracao = new Aspiracao(projeto, "10/03/2026");
        aspiracao.addOocito(new Oocito(projeto.getDoadora(), true));
        aspiracao.addOocito(new Oocito(projeto.getDoadora(), false));
        aspiracao.executar();

        aspiracao.cancelar();

        assertEquals(0, projeto.getNOocitos());
        assertEquals(0, projeto.getNOocitosViaveis());
    }

    @Test
    void naoDeveCancelarEtapaNaoRegistrada() {
        try {
            new Aspiracao(projeto, "10/03/2026").cancelar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Etapa nao registrada", e.getMessage());
        }
    }

    @Test
    void naoDeveRegistrarFIVSemEmbrioes() {
        try {
            new FIV(projeto, "11/03/2026", pai, 12).executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("FIV sem embrioes", e.getMessage());
        }
    }
}
