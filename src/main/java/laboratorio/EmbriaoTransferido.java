package laboratorio;

public class EmbriaoTransferido extends EstadoEmbriao {

    private EmbriaoTransferido() {};
    private static EmbriaoTransferido instance = new EmbriaoTransferido();
    public static EmbriaoTransferido getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Transferido";
    }
}
