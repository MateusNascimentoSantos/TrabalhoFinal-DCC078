package laboratorio;

public class Projeto implements Observador {

    private Cliente cliente;
    private MatrizDoadora doadora;
    private boolean ativo;
    private int nOocitos;
    private int nOocitosViaveis;
    private int nEmbrioes;
    private int nTransferidos;

    public Projeto(Cliente cliente, MatrizDoadora doadora) {
        this.cliente = cliente;
        this.doadora = doadora;
        this.ativo = true;
    }

    public void atualizar(Embriao embriao) {
        if (embriao.getEstado().getEstado().equals("Transferido")) {
            this.nTransferidos++;
        }
    }

    public void somarOocitos(int total, int viaveis) {
        this.nOocitos += total;
        this.nOocitosViaveis += viaveis;
    }

    public void somarEmbrioes(int quantidade) {
        this.nEmbrioes += quantidade;
    }

    public void encerrar() {
        this.ativo = false;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public MatrizDoadora getDoadora() {
        return doadora;
    }

    public void setDoadora(MatrizDoadora doadora) {
        this.doadora = doadora;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getNOocitos() {
        return nOocitos;
    }

    public int getNOocitosViaveis() {
        return nOocitosViaveis;
    }

    public int getNEmbrioes() {
        return nEmbrioes;
    }

    public int getNTransferidos() {
        return nTransferidos;
    }
}
