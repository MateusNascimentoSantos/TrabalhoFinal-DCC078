package laboratorio;

public class AvisoCliente implements Observador {

    private Cliente cliente;
    private String ultimaMensagem;

    public AvisoCliente(Cliente cliente) {
        this.cliente = cliente;
        this.ultimaMensagem = "";
    }

    public void atualizar(Embriao embriao) {
        this.ultimaMensagem = this.cliente.getNome() + ": embriao " + embriao.getRaca()
                + " agora esta " + embriao.getEstado().getEstado();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getUltimaMensagem() {
        return ultimaMensagem;
    }
}
