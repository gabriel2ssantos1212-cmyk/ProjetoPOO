package modelo.multas;

public class MultaFixa implements RegraMulta {

    private final double valorInicialMulta;

    public MultaFixa(double valorMulta) {
        this.valorInicialMulta = valorMulta;
    }

    @Override
    public String obterDescricao(){
        return "R$" + String.format("%.2f", valorInicialMulta) + " por dia";
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        if(diasAtraso <= 0) {
            return 0;
        }

        return diasAtraso * valorInicialMulta;

    }
}