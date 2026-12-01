package laboratorio;

public class ValidacaoLaudoDoadora extends Validacao {

    public void validar(Etapa etapa) {
        if (!etapa.getProjeto().getDoadora().getLaudo().isValido()) {
            throw new IllegalArgumentException("Laudo da doadora invalido");
        }
    }
}
