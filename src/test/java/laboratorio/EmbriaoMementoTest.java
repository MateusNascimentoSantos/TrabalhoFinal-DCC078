package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmbriaoMementoTest {

    Embriao embriao;

    @BeforeEach
    void setUp() {
        embriao = new Embriao("Quarto de Milha");
    }

    @Test
    void deveRestaurarOEstadoGuardado() {
        embriao.congelar();
        EmbriaoMemento memento = embriao.salvarEstado();

        embriao.descongelar();

        assertEquals("Descongelado", embriao.getEstado().getEstado());

        embriao.restaurarEstado(memento);

        assertEquals("Congelado", embriao.getEstado().getEstado());
    }

    @Test
    void deveRestaurarTambemAReceptora() {
        EmbriaoMemento memento = embriao.salvarEstado();
        embriao.setReceptora(new MatrizReceptora(47, "Receptora 47"));
        embriao.transferir();

        embriao.restaurarEstado(memento);

        assertEquals("Disponivel", embriao.getEstado().getEstado());
        assertNull(embriao.getReceptora());
    }
}
