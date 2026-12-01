package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmbriaoEstadoTest {

    Embriao embriao;

    @BeforeEach
    void setUp() {
        embriao = new Embriao("Quarto de Milha");
    }

    @Test
    void deveComecarDisponivel() {
        assertEquals("Disponivel", embriao.getEstado().getEstado());
    }

    @Test
    void deveCongelarEmbriaoDisponivel() {
        assertTrue(embriao.congelar());
        assertEquals("Congelado", embriao.getEstado().getEstado());
    }

    @Test
    void deveDescongelarEmbriaoCongelado() {
        embriao.congelar();

        assertTrue(embriao.descongelar());
        assertEquals("Descongelado", embriao.getEstado().getEstado());
    }

    @Test
    void deveTransferirEmbriaoDisponivel() {
        assertTrue(embriao.transferir());
        assertEquals("Transferido", embriao.getEstado().getEstado());
    }

    @Test
    void deveTransferirEmbriaoDescongelado() {
        embriao.congelar();
        embriao.descongelar();

        assertTrue(embriao.transferir());
        assertEquals("Transferido", embriao.getEstado().getEstado());
    }

    @Test
    void naoDeveCongelarEmbriaoDescongelado() {
        embriao.congelar();
        embriao.descongelar();

        assertFalse(embriao.congelar());
        assertEquals("Descongelado", embriao.getEstado().getEstado());
    }

    @Test
    void naoDeveSairDoEstadoTransferido() {
        embriao.transferir();

        assertFalse(embriao.congelar());
        assertFalse(embriao.descongelar());
        assertFalse(embriao.transferir());
        assertEquals("Transferido", embriao.getEstado().getEstado());
    }

    @Test
    void deveCompartilharAMesmaInstanciaDeEstadoEntreEmbrioes() {
        Embriao outro = new Embriao("Mangalarga");

        assertSame(embriao.getEstado(), outro.getEstado());
    }
}
