public class Assistente_adm extends Funcionario{
  public Assistente_adm(String matricula, String nome, double salario_base){
    super(matricula, nome, salario_base);
  }

  @Override
  public double aplicarAumento(){
   return super.getSalario_base() * 1.05;
  }
  
  @Override
  public double calcularSalario(){
    return aplicarAumento();
  } 
}