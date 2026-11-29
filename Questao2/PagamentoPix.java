public class PagamentoPix extends Pagamento{

    public PagamentoPix(String codigo_transacao, double valor_compra, String data_pagamento){
      super(codigo_transacao, valor_compra, data_pagamento);
    }

    @Override
    public double calcularValorFinal(){
        if(super.getValorCompra() <= 500){
            return super.getValorCompra() * 0.97;
        }

        if(super.getValorCompra() > 500){
            return super.getValorCompra() * 0.95;
        }
        
        return 0;
    }
}