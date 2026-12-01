package laboratorio;

public abstract class Etapa {

    private Projeto projeto;
    private String data;
    private Validacao validacao;
    private boolean registrada;

    public Etapa(Projeto projeto, String data) {
        this.projeto = projeto;
        this.data = data;
    }

    public void executar() {
        this.validarComum();
        if (this.validacao != null) {
            this.validacao.verificar(this);
        }
        this.validar();
        this.aplicar();
        this.registrada = true;
    }

    public void cancelar() {
        if (!this.registrada) {
            throw new IllegalArgumentException("Etapa nao registrada");
        }
        this.desfazer();
        this.registrada = false;
    }

    public void validarComum() {
        if (this.projeto == null) {
            throw new IllegalArgumentException("Projeto invalido");
        }
        if (this.data == null) {
            throw new IllegalArgumentException("Data invalida");
        }
    }

    public abstract void validar();
    public abstract void aplicar();
    public abstract void desfazer();

    public Projeto getProjeto() {
        return projeto;
    }

    public void setProjeto(Projeto projeto) {
        this.projeto = projeto;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Validacao getValidacao() {
        return validacao;
    }

    public void setValidacao(Validacao validacao) {
        this.validacao = validacao;
    }

    public boolean isRegistrada() {
        return registrada;
    }
}
