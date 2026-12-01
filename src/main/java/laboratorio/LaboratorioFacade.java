package laboratorio;

public class LaboratorioFacade {

    public static void registrarEtapa(Etapa etapa) {
        Validacao projetoAtivo = new ValidacaoProjetoAtivo();
        Validacao laudoDoadora = new ValidacaoLaudoDoadora();
        projetoAtivo.setProxima(laudoDoadora);
        etapa.setValidacao(projetoAtivo);
        etapa.executar();
    }

    public static Relatorio relatorioDoProjeto(Projeto projeto) {
        RelatorioBuilder builder = new RelatorioBuilder();
        return builder.setTitulo("Projeto de " + projeto.getCliente().getNome())
                .addIndicador(new TaxaOocitosViaveis(), projeto)
                .addIndicador(new TaxaConversaoEmEmbrioes(), projeto)
                .addLinha("Oocitos: " + projeto.getNOocitos())
                .addLinha("Embrioes: " + projeto.getNEmbrioes())
                .addLinha("Transferidos: " + projeto.getNTransferidos())
                .build();
    }
}
