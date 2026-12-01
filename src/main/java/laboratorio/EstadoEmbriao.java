package laboratorio;

public abstract class EstadoEmbriao {

    public abstract String getEstado();

    public boolean congelar(Embriao embriao) {
        return false;
    }

    public boolean descongelar(Embriao embriao) {
        return false;
    }

    public boolean transferir(Embriao embriao) {
        return false;
    }
}
