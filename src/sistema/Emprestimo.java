package sistema;

import java.time.LocalDate;

import usuarios.Pessoa;
import itens.ItemLaboratorio;

public class Emprestimo {

    private final ItemLaboratorio itemLaboratorio;
    private final Pessoa pessoaDevedora;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private double valorMulta;

    public Emprestimo(ItemLaboratorio item, Pessoa pessoa) {
        if(item == null || pessoa == null) {
            throw new IllegalArgumentException(
                "O item e a pessoa são obrigatórios."
            );
        }
        this.itemLaboratorio = item;
        this.pessoaDevedora = pessoa;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = dataEmprestimo.plusDays(item.obterPrazo());
        this.valorMulta = 0;
    }

    public int calcularDiasAtraso() {
        LocalDate dataReferencia;

        if(dataDevolucao != null) {
            dataReferencia = dataDevolucao;
        }
        else {
            dataReferencia = LocalDate.now();
        }
        
        long diferenca = dataReferencia.toEpochDay() - dataPrevista.toEpochDay();

        if(diferenca > 0) {
            return (int) diferenca;
        }

        return 0;
    }

    public void registrarDevolucao() {
        if(dataDevolucao != null) {
            throw new IllegalStateException(
                "Este empréstimo já foi devolvido."
            );
        }

        dataDevolucao = LocalDate.now();

        int diasAtraso = calcularDiasAtraso();
        valorMulta = itemLaboratorio.getRegraMulta().calcularMulta(diasAtraso);
    }

    public boolean estaDevolvido() {
        return dataDevolucao != null;
    }

    public ItemLaboratorio getItemLaboratorio() {
        return itemLaboratorio;
    }
    public Pessoa getPessoaDevedora() {
        return pessoaDevedora;
    }
    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }
    public LocalDate getDataPrevista() {
        return dataPrevista;
    }
    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }
    public double getValorMulta() {
        return valorMulta;
    }


}
