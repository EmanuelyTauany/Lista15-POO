public abstract class Funcionario {
    private String matricula;
    private String nome;
    private double salario_base;
    
    public Funcionario(String matricula, String nome, double salario_base){
        this.matricula = matricula;
        this.nome = nome;
        this.salario_base = salario_base;

    }

public String getMatricula(){
    return matricula;
}

public String getNome(){
    return nome;
}

public double getSalario_base(){
    return salario_base;
}

public double aplicarAumento(){
   return this.salario_base;
}

public abstract double calcularSalario();

}