package laboratorio;

public class EmbriaoDescongelado extends EstadoEmbriao {

    private EmbriaoDescongelado() {};
    private static EmbriaoDescongelado instance = new EmbriaoDescongelado();
    public static EmbriaoDescongelado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Descongelado";
    }

    public boolean transferir(Embriao embriao) {
        embriao.setEstado(EmbriaoTransferido.getInstance());
        return true;
    }
}
