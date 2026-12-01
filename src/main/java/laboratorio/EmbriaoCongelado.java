package laboratorio;

public class EmbriaoCongelado extends EstadoEmbriao {

    private EmbriaoCongelado() {};
    private static EmbriaoCongelado instance = new EmbriaoCongelado();
    public static EmbriaoCongelado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Congelado";
    }

    public boolean descongelar(Embriao embriao) {
        embriao.setEstado(EmbriaoDescongelado.getInstance());
        return true;
    }
}
