package laboratorio;

public class LaboratorioFacade {

    public static void registrarEtapa(Etapa etapa) {
        Validacao projetoAtivo = new ValidacaoProjetoAtivo();
        Validacao laudoDoadora = new ValidacaoLaudoDoadora();
        projetoAtivo.setProxima(laudoDoadora);
        etapa.setValidacao(projetoAtivo);
        etapa.executar();
    }
}
