public class PagamentoCartao extends Pagamento{
    private int quantidade_parcelas;
    
    public PagamentoCartao(String codigo_transacao,double valor_compra, String data_pagamento, int quantidade_parcelas){
      super(codigo_transacao, valor_compra, data_pagamento);
      this.quantidade_parcelas = quantidade_parcelas;
    }
    
    public int getQuantParc(){
        return quantidade_parcelas;
    }

    @Override
    public double calcularValorFinal(){
      
       if(getQuantParc() >= 2 && getQuantParc() <= 6){
          return super.getValorCompra()  * 1.05;
       }
        
       if(getQuantParc() >=7 && getQuantParc() <= 12){
          return super.getValorCompra() + 1.10;
       }
       
        return super.getValorCompra();

    }
}