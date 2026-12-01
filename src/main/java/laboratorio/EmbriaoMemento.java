package laboratorio;

public class EmbriaoMemento {

    private EstadoEmbriao estado;
    private MatrizReceptora receptora;

    public EmbriaoMemento(EstadoEmbriao estado, MatrizReceptora receptora) {
        this.estado = estado;
        this.receptora = receptora;
    }

    public EstadoEmbriao getEstado() {
        return estado;
    }

    public MatrizReceptora getReceptora() {
        return receptora;
    }
}
