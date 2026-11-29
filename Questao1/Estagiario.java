public class Estagiario extends Funcionario {
    public Estagiario(String matricula, String nome, double salario_base){
       super(matricula, nome, salario_base);
    }

    @Override
    public double aplicarAumento(){
        return super.getSalario_base() * 0.60;
    }
   
    @Override
    public double calcularSalario(){
     return aplicarAumento() + super.getSalario_base();
    }
}