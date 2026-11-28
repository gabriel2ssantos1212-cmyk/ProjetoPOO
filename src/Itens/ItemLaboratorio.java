package Itens;

import Multas.*;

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

}
