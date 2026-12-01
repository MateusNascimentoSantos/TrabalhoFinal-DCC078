package laboratorio;

public class Oocito {

    private MatrizDoadora mae;
    private boolean viavel;

    public Oocito(MatrizDoadora mae, boolean viavel) {
        this.mae = mae;
        this.viavel = viavel;
    }

    public MatrizDoadora getMae() {
        return mae;
    }

    public void setMae(MatrizDoadora mae) {
        this.mae = mae;
    }

    public boolean isViavel() {
        return viavel;
    }

    public void setViavel(boolean viavel) {
        this.viavel = viavel;
    }
}
