package sistema;

import java.time.LocalDate;

import usuarios.Pessoa;
import itens.ItemLaboratorio;

public class Emprestimo {

    private final ItemLaboratorio itemLaboratorio;
    private final Pessoa pessoaDevedora;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevista;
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

        if(estaDevolvido()) {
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

    @Override
    public String toString() {
        return
                "\nItem Emprestado:\n" + itemLaboratorio + "\n" +
                "\nResponsável: (" + pessoaDevedora + ")" +
                "\nData do empréstimo: " + dataEmprestimo +
                "\nData prevista para devolução: " + dataPrevista +
                "\nData de devolução: " +
                (estaDevolvido() ? dataDevolucao : "Pendente") +
                "\nSituação: " + (estaDevolvido() ? "Devolvido" : "Em andamento") +
                "\nDias de atraso: " + calcularDiasAtraso() +
                "\nValor da multa: R$ " + String.format("%.2f", valorMulta);
    }

    public void registrarDevolucao() {
        if(estaDevolvido()) {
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
