package modelo.multas;

public class MultaIsenta implements RegraMulta {

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0;
    }

    @Override
    public String obterDescricao() {
        return "R$"  + String.format("%.2f", 0.0) +  " por dia";
    }
}
