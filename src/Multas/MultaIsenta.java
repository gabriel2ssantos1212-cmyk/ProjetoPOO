package Multas;

public class MultaIsenta implements RegraMulta {

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0;
    }
}
