package laboratorio;

public class EmbriaoDisponivel extends EstadoEmbriao {

    private EmbriaoDisponivel() {};
    private static EmbriaoDisponivel instance = new EmbriaoDisponivel();
    public static EmbriaoDisponivel getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Disponivel";
    }

    public boolean congelar(Embriao embriao) {
        embriao.setEstado(EmbriaoCongelado.getInstance());
        return true;
    }

    public boolean transferir(Embriao embriao) {
        embriao.setEstado(EmbriaoTransferido.getInstance());
        return true;
    }
}
