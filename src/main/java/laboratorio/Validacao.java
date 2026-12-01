package laboratorio;

public abstract class Validacao {

    private Validacao proxima;

    public void setProxima(Validacao proxima) {
        this.proxima = proxima;
    }

    public void verificar(Etapa etapa) {
        this.validar(etapa);
        if (this.proxima != null) {
            this.proxima.verificar(etapa);
        }
    }

    public abstract void validar(Etapa etapa);
}
