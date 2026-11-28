package Multas;

public class MultaFixa implements RegraMulta {

    private final double valorInicialMulta;

    public MultaFixa(double valorMulta) {
        this.valorInicialMulta = valorMulta;
    }

    @Override
    public double calcularMulta(int diasAtraso) {

        return diasAtraso * valorInicialMulta;

    }
}