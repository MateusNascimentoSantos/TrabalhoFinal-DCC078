package laboratorio;

public class RelatorioBuilder {

    private Relatorio relatorio;

    public RelatorioBuilder() {
        relatorio = new Relatorio();
    }

    public Relatorio build() {
        if (relatorio.getTitulo().equals("")) {
            throw new IllegalArgumentException("Titulo invalido");
        }
        if (relatorio.getIndicadores().isEmpty()) {
            throw new IllegalArgumentException("Relatorio sem indicadores");
        }
        return relatorio;
    }

    public RelatorioBuilder setTitulo(String titulo) {
        relatorio.setTitulo(titulo);
        return this;
    }

    public RelatorioBuilder addIndicador(Taxa taxa, Projeto projeto) {
        relatorio.getIndicadores().add(taxa.getNome() + ": " + taxa.calcular(projeto));
        return this;
    }

    public RelatorioBuilder addLinha(String linha) {
        relatorio.getLinhas().add(linha);
        return this;
    }
}
