package laboratorio;

public class TaxaOocitosViaveis implements Taxa {

    public String getNome() {
        return "Taxa de oocitos viaveis";
    }

    public float calcular(Projeto projeto) {
        if (projeto.getNOocitos() == 0) {
            return 0;
        }
        return (float) projeto.getNOocitosViaveis() / projeto.getNOocitos();
    }
}
