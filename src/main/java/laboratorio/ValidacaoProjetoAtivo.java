package laboratorio;

public class ValidacaoProjetoAtivo extends Validacao {

    public void validar(Etapa etapa) {
        if (!etapa.getProjeto().isAtivo()) {
            throw new IllegalArgumentException("Projeto encerrado");
        }
    }
}
