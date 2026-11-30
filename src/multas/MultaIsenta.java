package multas;

public class MultaIsenta implements RegraMulta {

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0;
    }

    @Override
    public String obterDescricao() {
        return "R$"  + 0 +  " por dia";
    }
}
