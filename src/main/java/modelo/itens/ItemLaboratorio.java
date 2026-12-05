package modelo.itens;

import modelo.multas.*;

public abstract class ItemLaboratorio {

    private final String patrimonio;
    private final String descricao;
    private final RegraMulta regraMulta;

    abstract public int obterPrazo();

    public ItemLaboratorio(String patrimonio, String descricao, RegraMulta regraMulta){

        this.patrimonio = patrimonio;
        this.descricao = descricao;
        this.regraMulta = regraMulta;

    }

    @Override
    public String toString(){
        return getClass().getSimpleName() + " " + patrimonio + " - " + descricao;
    }

    public String getPatrimonio() {
        return patrimonio;
    }
    public String getDescricao() {
        return descricao;
    }
    public RegraMulta getRegraMulta() {
        return regraMulta;
    }

}
