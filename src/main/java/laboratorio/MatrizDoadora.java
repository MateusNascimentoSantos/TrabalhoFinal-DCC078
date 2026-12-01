package laboratorio;

public class MatrizDoadora {

    private String nome;
    private String raca;
    private ILaudo laudo;

    public MatrizDoadora(String nome, String raca, ILaudo laudo) {
        this.nome = nome;
        this.raca = raca;
        this.laudo = laudo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public ILaudo getLaudo() {
        return laudo;
    }

    public void setLaudo(ILaudo laudo) {
        this.laudo = laudo;
    }
}
