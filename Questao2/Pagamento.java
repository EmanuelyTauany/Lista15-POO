public abstract class Pagamento {
   private String codigo_transacao;
   private double valor_compra;
   private String data_pagamento;

   public Pagamento(String codigo_transacao, double valor_compra, String data_pagamento){
     this.codigo_transacao = codigo_transacao;
     this.valor_compra = valor_compra;
     this.data_pagamento = data_pagamento;
    
   } 

   public String getCodTrans(){
    return codigo_transacao;
   }

   public double getValorCompra(){
    return valor_compra;
   }

   public String getDataPag(){
    return data_pagamento;
   }

   public abstract double calcularValorFinal();

}