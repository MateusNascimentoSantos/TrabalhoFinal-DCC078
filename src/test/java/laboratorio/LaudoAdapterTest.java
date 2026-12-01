package laboratorio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaudoAdapterTest {

    @Test
    void deveAceitarLaudoNegativoDentroDoPrazo() {
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120));

        assertTrue(laudo.isValido());
        assertEquals("AIE: NEG - vence em 120 dias", laudo.getResumo());
    }

    @Test
    void deveRecusarLaudoVencido() {
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 0));

        assertFalse(laudo.isValido());
    }

    @Test
    void deveRecusarLaudoPositivo() {
        ILaudo laudo = new LaudoAdapter(new LaudoLaboratorio("AIE", "POS", 120));

        assertFalse(laudo.isValido());
    }
}
