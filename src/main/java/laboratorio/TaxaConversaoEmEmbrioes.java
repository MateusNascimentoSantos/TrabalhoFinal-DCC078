package laboratorio;

public class TaxaConversaoEmEmbrioes implements Taxa {

    public String getNome() {
        return "Taxa de conversao em embrioes";
    }

    public float calcular(Projeto projeto) {
        if (projeto.getNOocitosViaveis() == 0) {
            return 0;
        }
        return (float) projeto.getNEmbrioes() / projeto.getNOocitosViaveis();
    }
}
