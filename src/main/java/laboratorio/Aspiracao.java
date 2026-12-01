package laboratorio;

import java.util.ArrayList;
import java.util.List;

public class Aspiracao extends Etapa {

    private List<Oocito> oocitos = new ArrayList<Oocito>();

    public Aspiracao(Projeto projeto, String data) {
        super(projeto, data);
    }

    public void addOocito(Oocito oocito) {
        this.oocitos.add(oocito);
    }

    public int getTotalViaveis() {
        int total = 0;
        for (Oocito oocito : oocitos) {
            if (oocito.isViavel()) {
                total++;
            }
        }
        return total;
    }

    public void validar() {
        if (this.oocitos.isEmpty()) {
            throw new IllegalArgumentException("Aspiracao sem oocitos");
        }
    }

    public void aplicar() {
        this.getProjeto().somarOocitos(this.oocitos.size(), this.getTotalViaveis());
    }

    public void desfazer() {
        this.getProjeto().somarOocitos(-this.oocitos.size(), -this.getTotalViaveis());
    }

    public List<Oocito> getOocitos() {
        return oocitos;
    }
}
