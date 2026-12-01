package laboratorio;

public class Transferencia extends Etapa {

    private Embriao embriao;
    private MatrizReceptora receptora;
    private EmbriaoMemento memento;

    public Transferencia(Projeto projeto, String data, Embriao embriao, MatrizReceptora receptora) {
        super(projeto, data);
        this.embriao = embriao;
        this.receptora = receptora;
    }

    public void validar() {
        if (this.embriao == null) {
            throw new IllegalArgumentException("Embriao invalido");
        }
        if (this.receptora == null) {
            throw new IllegalArgumentException("Receptora invalida");
        }
    }

    public void aplicar() {
        this.memento = this.embriao.salvarEstado();
        if (!this.embriao.transferir()) {
            throw new IllegalArgumentException("Nao e possivel transferir embriao em "
                    + this.embriao.getEstado().getEstado());
        }
        this.embriao.setReceptora(this.receptora);
    }

    public void desfazer() {
        this.embriao.restaurarEstado(this.memento);
    }

    public Embriao getEmbriao() {
        return embriao;
    }

    public MatrizReceptora getReceptora() {
        return receptora;
    }
}
