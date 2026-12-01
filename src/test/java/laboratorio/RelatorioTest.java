package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioTest {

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
    void deveMontarORelatorioDoProjeto() {
        Relatorio relatorio = LaboratorioFacade.relatorioDoProjeto(projeto);

        assertEquals("Projeto de Haras Boa Vista\n" +
                "Taxa de oocitos viaveis: 0.75\n" +
                "Taxa de conversao em embrioes: 0.25\n" +
                "Oocitos: 16\n" +
                "Embrioes: 3\n" +
                "Transferidos: 0\n", relatorio.getTexto());
    }

    @Test
    void naoDeveMontarRelatorioSemTitulo() {
        try {
            new RelatorioBuilder().addLinha("Oocitos: 16").build();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Titulo invalido", e.getMessage());
        }
    }

    @Test
    void naoDeveMontarRelatorioSemIndicadores() {
        try {
            new RelatorioBuilder().setTitulo("Projeto").build();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Relatorio sem indicadores", e.getMessage());
        }
    }
}
