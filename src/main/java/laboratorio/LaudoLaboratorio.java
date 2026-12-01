package laboratorio;

public class LaudoLaboratorio {

    private String exame;
    private String resultado;
    private int diasParaVencer;

    public LaudoLaboratorio(String exame, String resultado, int diasParaVencer) {
        this.exame = exame;
        this.resultado = resultado;
        this.diasParaVencer = diasParaVencer;
    }

    public String getExame() {
        return exame;
    }

    public void setExame(String exame) {
        this.exame = exame;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public void setDiasParaVencer(int diasParaVencer) {
        this.diasParaVencer = diasParaVencer;
    }
}
