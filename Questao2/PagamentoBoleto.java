public class PagamentoBoleto extends Pagamento{
   
   private int quantidade_dias;

   public PagamentoBoleto(String codigo_transacao, double valor_compra, String data_pagamento, int quantidade_dias){
     super(codigo_transacao, valor_compra, data_pagamento);
     this.quantidade_dias = quantidade_dias;
   }

   public int getQuantDias(){
     return quantidade_dias;
   }

   @Override
   public double calcularValorFinal(){
     if(getQuantDias() <= 5){
        return super.getValorCompra() * 0.97;
     }

     if(getQuantDias() > 10){
        return super.getValorCompra() * 1.02;
     }

     return super.getValorCompra();
     
   } 
}