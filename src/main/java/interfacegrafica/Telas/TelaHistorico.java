package interfacegrafica.Telas;

import servico.sistema.ServicoEmprestimos;

public class TelaHistorico extends TelaListaEmprestimos {

    public TelaHistorico(ServicoEmprestimos servico) {

        super(
                servico,
                servico.getListaEmprestimos(),
                "Não há empréstimos registrados."
        );
    }
}