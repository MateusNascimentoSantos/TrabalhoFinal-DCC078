package laboratorio;

import java.util.ArrayList;
import java.util.List;

public class FIV extends Etapa {

    private MatrizDoadora mae;
    private MachoReprodutor pai;
    private int oocitosFecundados;
    private List<Embriao> embrioes = new ArrayList<Embriao>();

    public FIV(Projeto projeto, String data, MachoReprodutor pai, int oocitosFecundados) {
        super(projeto, data);
        this.mae = projeto.getDoadora();
        this.pai = pai;
        this.oocitosFecundados = oocitosFecundados;
    }

    public Embriao acasalamento() {
        Embriao embriao = new Embriao(this.calcularRaca());
        this.embrioes.add(embriao);
        return embriao;
    }

    public String calcularRaca() {
        if (this.mae.getRaca().equals(this.pai.getRaca())) {
            return this.mae.getRaca();
        }
        return "Mestico";
    }

    public void validar() {
        if (this.pai == null) {
            throw new IllegalArgumentException("Macho reprodutor invalido");
        }
        if (this.oocitosFecundados <= 0) {
            throw new IllegalArgumentException("Nenhum oocito fecundado");
        }
        if (this.embrioes.isEmpty()) {
            throw new IllegalArgumentException("FIV sem embrioes");
        }
    }

    public void aplicar() {
        this.getProjeto().somarEmbrioes(this.embrioes.size());
    }

    public void desfazer() {
        this.getProjeto().somarEmbrioes(-this.embrioes.size());
    }

    public MatrizDoadora getMae() {
        return mae;
    }

    public MachoReprodutor getPai() {
        return pai;
    }

    public int getOocitosFecundados() {
        return oocitosFecundados;
    }

    public List<Embriao> getEmbrioes() {
        return embrioes;
    }
}
