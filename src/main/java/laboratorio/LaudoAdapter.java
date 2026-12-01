package laboratorio;

public class LaudoAdapter implements ILaudo {

    private LaudoLaboratorio laudoLaboratorio;

    public LaudoAdapter(LaudoLaboratorio laudoLaboratorio) {
        this.laudoLaboratorio = laudoLaboratorio;
    }

    public boolean isValido() {
        return this.laudoLaboratorio.getResultado().equals("NEG")
                && this.laudoLaboratorio.getDiasParaVencer() > 0;
    }

    public String getResumo() {
        return this.laudoLaboratorio.getExame() + ": " + this.laudoLaboratorio.getResultado()
                + " - vence em " + this.laudoLaboratorio.getDiasParaVencer() + " dias";
    }
}
