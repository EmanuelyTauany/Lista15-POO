public class Gerente extends Funcionario {

   public Gerente(String matricula, String nome, double salario_base){
    super(matricula, nome, salario_base);
   }

   @Override
   public double aplicarAumento(){
    return super.getSalario_base() * 0.2;
   } 

   @Override
   public double calcularSalario(){
    return aplicarAumento() + super.getSalario_base();
   }   
}