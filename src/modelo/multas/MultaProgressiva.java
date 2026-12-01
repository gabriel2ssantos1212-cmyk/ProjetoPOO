package modelo.multas;

public class MultaProgressiva implements RegraMulta {

    private final double valorInicialMulta;
    private final double razaoAumentoMulta;

    public MultaProgressiva(double valorMulta, double razaoAumentoMulta) {
        this.valorInicialMulta = valorMulta;
        this.razaoAumentoMulta = razaoAumentoMulta;
    }

    @Override
    public String obterDescricao() {
        return "R$" + String.format("%.2f", valorInicialMulta) + " aumentando em R$"+ String.format("%.2f", razaoAumentoMulta) + " por dia";
    }

    @Override
    public double calcularMulta(int diasAtraso) {

        if (diasAtraso <= 0) {
            return 0.0;
        }
        double ultimoValorMulta = valorInicialMulta + (diasAtraso - 1) * razaoAumentoMulta;

        return (diasAtraso * (valorInicialMulta + ultimoValorMulta)) / 2.0;
    }
}