package Multas;

public class MultaProgressiva implements RegraMulta {

    private final double valorInicialMulta;

    public MultaProgressiva(double valorMulta) {
        this.valorInicialMulta = valorMulta;
    }

    @Override
    public double calcularMulta(int diasAtraso) {

        double ultimoValorMulta = valorInicialMulta + (diasAtraso - 1) * 5;

        return (diasAtraso * (valorInicialMulta + ultimoValorMulta)) / 2.0;
    }
}