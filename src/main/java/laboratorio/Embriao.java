package laboratorio;

import java.util.ArrayList;
import java.util.List;

public class Embriao {

    private String raca;
    private String sexo;
    private EstadoEmbriao estado;
    private MatrizReceptora receptora;
    private List<Observador> observadores = new ArrayList<Observador>();

    public Embriao(String raca) {
        this.raca = raca;
        this.sexo = "Indefinido";
        this.estado = EmbriaoDisponivel.getInstance();
    }

    public void adicionarObservador(Observador observador) {
        this.observadores.add(observador);
    }

    public void notificar() {
        for (Observador observador : observadores) {
            observador.atualizar(this);
        }
    }

    public boolean congelar() {
        return this.estado.congelar(this);
    }

    public boolean descongelar() {
        return this.estado.descongelar(this);
    }

    public boolean transferir() {
        return this.estado.transferir(this);
    }

    public EmbriaoMemento salvarEstado() {
        return new EmbriaoMemento(this.estado, this.receptora);
    }

    public void restaurarEstado(EmbriaoMemento memento) {
        this.estado = memento.getEstado();
        this.receptora = memento.getReceptora();
        this.notificar();
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public EstadoEmbriao getEstado() {
        return estado;
    }

    public void setEstado(EstadoEmbriao estado) {
        this.estado = estado;
        this.notificar();
    }

    public MatrizReceptora getReceptora() {
        return receptora;
    }

    public void setReceptora(MatrizReceptora receptora) {
        this.receptora = receptora;
    }
}
