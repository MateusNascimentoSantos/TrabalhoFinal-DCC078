package laboratorio;

public class Embriao {

    private String raca;
    private String sexo;
    private EstadoEmbriao estado;
    private MatrizReceptora receptora;

    public Embriao(String raca) {
        this.raca = raca;
        this.sexo = "Indefinido";
        this.estado = EmbriaoDisponivel.getInstance();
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
    }

    public MatrizReceptora getReceptora() {
        return receptora;
    }

    public void setReceptora(MatrizReceptora receptora) {
        this.receptora = receptora;
    }
}
