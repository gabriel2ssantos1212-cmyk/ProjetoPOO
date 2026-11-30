package multas;

public class MultaProgressiva implements RegraMulta {

    private final double valorInicialMulta;
    private final double razaoAumentoMulta;

    public MultaProgressiva(double valorMulta, double razaoAumentoMulta) {
        this.valorInicialMulta = valorMulta;
        this.razaoAumentoMulta = razaoAumentoMulta;
    }

    @Override
    public String obterDescricao() {
        return "R$ " + valorInicialMulta + " aumentando de "+ razaoAumentoMulta + " por dia";
    }

    @Override
    public double calcularMulta(int diasAtraso) {

        double ultimoValorMulta = valorInicialMulta + (diasAtraso - 1) * razaoAumentoMulta;

        return (diasAtraso * (valorInicialMulta + ultimoValorMulta)) / 2.0;
    }
}