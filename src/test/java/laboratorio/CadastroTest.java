package laboratorio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CadastroTest {

    Cliente cliente;
    MatrizDoadora doadora;
    Projeto projeto;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Haras Boa Vista", "34 99712-8890");
        doadora = new MatrizDoadora("Estrela da Manha", "Quarto de Milha",
                new LaudoAdapter(new LaudoLaboratorio("AIE", "NEG", 120)));
        projeto = new Projeto(cliente, doadora);
    }

    @Test
    void deveAbrirOProjetoAtivo() {
        assertTrue(projeto.isAtivo());
        assertEquals("Haras Boa Vista", projeto.getCliente().getNome());
        assertEquals("Estrela da Manha", projeto.getDoadora().getNome());
    }

    @Test
    void deveEncerrarOProjeto() {
        projeto.encerrar();

        assertFalse(projeto.isAtivo());
    }

    @Test
    void deveSomarOocitosEEmbrioes() {
        projeto.somarOocitos(16, 12);
        projeto.somarEmbrioes(3);

        assertEquals(16, projeto.getNOocitos());
        assertEquals(12, projeto.getNOocitosViaveis());
        assertEquals(3, projeto.getNEmbrioes());
    }

    @Test
    void deveRegistrarOocitoDaDoadora() {
        Oocito oocito = new Oocito(doadora, true);

        assertEquals("Estrela da Manha", oocito.getMae().getNome());
        assertTrue(oocito.isViavel());
    }
}
