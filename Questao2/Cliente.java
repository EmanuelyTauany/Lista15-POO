import java.util.ArrayList;

public class Cliente {
    private String cpf;
    private String nome;
    ArrayList<Pagamento> pagamentos = new ArrayList<>();   

   public Cliente(String cpf, String nome){
     this.cpf = cpf;
     this.nome = nome;
   }

   public String getCPF(){
    return cpf;
   }

   public String getNome(){
    return nome;
   }

   public ArrayList<Pagamento> getPagamentos(){
    return pagamentos;
   }

   public void setNome(String nome){
     this.nome = nome;
   }
   
}