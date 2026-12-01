package laboratorio;

import java.util.ArrayList;
import java.util.List;

public class Relatorio {

    private String titulo;
    private List<String> indicadores = new ArrayList<String>();
    private List<String> linhas = new ArrayList<String>();

    public Relatorio() {
        this.titulo = "";
    }

    public String getTexto() {
        String texto = this.titulo + "\n";
        for (String indicador : indicadores) {
            texto += indicador + "\n";
        }
        for (String linha : linhas) {
            texto += linha + "\n";
        }
        return texto;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<String> getIndicadores() {
        return indicadores;
    }

    public List<String> getLinhas() {
        return linhas;
    }
}
