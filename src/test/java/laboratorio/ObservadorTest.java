package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObservadorTest {

    Projeto projeto;
    Embriao embriao;
    AvisoCliente aviso;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));
        MatrizDoadora doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha", laudo);
        projeto = new Projeto(cliente, doadora);
        aviso = new AvisoCliente(cliente);
        embriao = new Embriao("Quarto de Milha");
        embriao.adicionarObservador(aviso);
        embriao.adicionarObservador(projeto);
    }

    @Test
    void deveAvisarOClienteQuandoOEmbriaoMuda() {
        embriao.congelar();

        assertEquals("Haras Boa Vista: embriao Quarto de Milha agora esta Congelado",
                aviso.getUltimaMensagem());
    }

    @Test
    void deveContarOsEmbrioesTransferidosNoProjeto() {
        embriao.transferir();

        assertEquals(1, projeto.getNTransferidos());
    }

    @Test
    void naoDeveContarTransferenciaQuandoApenasCongela() {
        embriao.congelar();

        assertEquals(0, projeto.getNTransferidos());
    }

    @Test
    void deveAvisarTambemQuandoOLancamentoEEstornado() {
        MatrizReceptora receptora = new MatrizReceptora(47, "Receptora 47");
        Transferencia transferencia = new Transferencia(projeto, "21/03/2026", embriao, receptora);
        LaboratorioFacade.registrarEtapa(transferencia);

        transferencia.cancelar();

        assertEquals("Haras Boa Vista: embriao Quarto de Milha agora esta Disponivel",
                aviso.getUltimaMensagem());
    }
}
