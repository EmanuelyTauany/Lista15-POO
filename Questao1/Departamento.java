import java.util.ArrayList;

public class Departamento {
    private String codigo;
    private String nome;
    private String sigla;
    private ArrayList <Funcionario> funcionarios = new ArrayList<Funcionario>();


    public Departamento(String codigo, String nome, String sigla){
      this.codigo = codigo;
      this.nome = nome;
      this.sigla = sigla;
    }

    public String getCodigo(){
      return codigo;
    } 

    public String getNome(){
      return nome;
    }    

    public String getSigla(){
      return sigla;
    }

    public ArrayList<Funcionario> getFuncionarios(){
      return funcionarios;
    }

}