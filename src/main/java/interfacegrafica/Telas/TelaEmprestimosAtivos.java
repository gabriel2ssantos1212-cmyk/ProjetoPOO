package interfacegrafica.Telas;

import servico.sistema.ServicoEmprestimos;

public class TelaEmprestimosAtivos extends TelaListaEmprestimos {

    public TelaEmprestimosAtivos(ServicoEmprestimos servico) {

        super(
                servico,
                servico.listarEmprestimosAtivos(),
                "Não há emprestimos ativos no momento."
        );
    }
}
