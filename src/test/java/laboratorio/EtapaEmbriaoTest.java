package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EtapaEmbriaoTest {

    Projeto projeto;
    Embriao embriao;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
        embriao = new Embriao("Quarto de Milha");
    }

    @Test
    void deveCongelarOEmbriao() {
        new Congelamento(projeto, "12/03/2026", embriao).executar();

        assertEquals("Congelado", embriao.getEstado().getEstado());
    }

    @Test
    void deveDescongelarOEmbriao() {
        new Congelamento(projeto, "12/03/2026", embriao).executar();

        new Descongelamento(projeto, "20/03/2026", embriao).executar();

        assertEquals("Descongelado", embriao.getEstado().getEstado());
    }

    @Test
    void deveTransferirEDefinirAReceptora() {
        MatrizReceptora receptora = new MatrizReceptora(47, "Receptora 47");

        new Transferencia(projeto, "21/03/2026", embriao, receptora).executar();

        assertEquals("Transferido", embriao.getEstado().getEstado());
        assertEquals(47, embriao.getReceptora().getNumero());
    }

    @Test
    void deveEstornarATransferenciaDevolvendoOEstadoAnterior() {
        new Congelamento(projeto, "12/03/2026", embriao).executar();
        new Descongelamento(projeto, "20/03/2026", embriao).executar();
        MatrizReceptora receptora = new MatrizReceptora(47, "Receptora 47");
        Transferencia transferencia = new Transferencia(projeto, "21/03/2026", embriao, receptora);
        transferencia.executar();

        transferencia.cancelar();

        assertEquals("Descongelado", embriao.getEstado().getEstado());
        assertNull(embriao.getReceptora());
    }

    @Test
    void naoDeveCongelarEmbriaoJaDescongelado() {
        try {
            new Congelamento(projeto, "12/03/2026", embriao).executar();
            new Descongelamento(projeto, "20/03/2026", embriao).executar();

            new Congelamento(projeto, "22/03/2026", embriao).executar();
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Nao e possivel congelar embriao em Descongelado", e.getMessage());
        }
    }
}
