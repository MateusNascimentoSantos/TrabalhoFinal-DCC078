package laboratorio;

public class Congelamento extends Etapa {

    private Embriao embriao;
    private EmbriaoMemento memento;

    public Congelamento(Projeto projeto, String data, Embriao embriao) {
        super(projeto, data);
        this.embriao = embriao;
    }

    public void validar() {
        if (this.embriao == null) {
            throw new IllegalArgumentException("Embriao invalido");
        }
    }

    public void aplicar() {
        this.memento = this.embriao.salvarEstado();
        if (!this.embriao.congelar()) {
            throw new IllegalArgumentException("Nao e possivel congelar embriao em "
                    + this.embriao.getEstado().getEstado());
        }
    }

    public void desfazer() {
        this.embriao.restaurarEstado(this.memento);
    }

    public Embriao getEmbriao() {
        return embriao;
    }
}
