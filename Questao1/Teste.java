import java.util.Scanner;
import java.util.ArrayList;

public class Teste {
    
   public static ArrayList<Departamento> departamentos = new ArrayList<Departamento>(); 
   public static Scanner scanner = new Scanner(System.in);

    public static void main (String args[]){

    int resp; 

    do{
    System.out.print("MENU: Departamentos\n1. Cadastrar novo departamento\n2.Cadastrar novo funcionário\n3.Aplicar aumento aos funcionários de um departamento\n4.Listar funcionários de um departamento\n5.Listar todos os departamentos, número de funcionarios e o valor total da folha de pagamento\n6. Exibir a folha de pagamento\n0.Sair\nR=");
      resp = scanner.nextInt();
      scanner.nextLine();

      switch(resp){
        
        case 1:
         cadastrarDepartamento();
         break;
        
        case 2:
         cadastrarFuncionario();
         break;
        
        case 3:
         aplicarAumentos();
         break;
        
        case 4:
         listarFuncionarios();
         break;
        
        case 5:
         listTotal();
         break;
        
        case 6:
         folhaPagamento();
         break;
        
        case 0:
         break;

        default:
         System.out.println("Opção digitada inválida!");
         break;
      }

    }while(resp!=0);         
    }

public static void cadastrarDepartamento(){
   System.out.println("Digite o código do departamento: ");
   String codigo = scanner.nextLine();
   System.out.println("Digite o nome do departamento: ");
   String nome = scanner.nextLine();
   System.out.println("Digite a sigla do departamento: ");
   String sigla = scanner.nextLine();

   Departamento dep = new Departamento(codigo, nome, sigla);
   departamentos.add(dep);

}

public static void cadastrarFuncionario(){
   
   System.out.println("Digite a sigla do departamento que você deseja adicionar o novo funcionário:");
   String sigla = scanner.nextLine();

   for(int i=0; i<departamentos.size(); i++){
      if(sigla.equals(departamentos.get(i).getSigla())){
         System.out.println("Digite a matrícula do funcionário:");
         String matricula = scanner.nextLine();
         System.out.println("Digite o nome do funcionário:");
         String nome = scanner.nextLine();
         
         double salario_b;
         
         do{
         System.out.println("Digite o salário base do funcionário:");
         
         salario_b = scanner.nextDouble();
         
         if(salario_b < 0){
           throw new ValorInvalidoException("Valor salarial inválido!");
         }
         
         }while(salario_b < 0);

         int opc;

         do{
         System.out.print("Digite qual tipo de funcionário você deesja cadastrar: 1. Gerente\n2. Assistente Administrativo\n3. Estagiário\nR= ");
         opc = scanner.nextInt();
         switch(opc){
           case 1:
            Funcionario gerente = new Gerente(matricula, nome, salario_b);
            departamentos.get(i).getFuncionarios().add(gerente);
            System.out.println("Gerente cadastrado com sucesso!");
            break;
         
           case 2:
            Funcionario assist_adm = new Assistente_adm(matricula, nome, salario_b);
            departamentos.get(i).getFuncionarios().add(assist_adm);
            System.out.println("Assistente administrativo cadastrado com sucesso!");
            break;
           

           case  3:
            Funcionario estagiario = new Estagiario(matricula, nome, salario_b);
            departamentos.get(i).getFuncionarios().add(estagiario);
            System.out.println("Estagiário cadastrado com sucesso!");
            break;
           
           default:
            System.out.println("Opção digitada inválida!");
            opc = 0;
         }
         }while(opc==0);
      } else{
         throw new DepartamentoNaoEncontradoException("Departamento " + sigla + " não encontrado!");
      }
   }
   
}

public static void aplicarAumentos(){
   System.out.println("Digite aqui a sigla do departamento que você deseja aumentar os salários:");
   String sigla = scanner.nextLine();
   
   for(int i=0; i<departamentos.size(); i++){
    if(sigla.equals(departamentos.get(i).getSigla())){
       Departamento dp_escolhido = departamentos.get(i);
      for(int y=0; y<dp_escolhido.getFuncionarios().size(); y++){
         double aumento = dp_escolhido.getFuncionarios().get(i).aplicarAumento();
         System.out.println("Funcionário: " + dp_escolhido.getFuncionarios().get(i).getNome() + "\nAumento de salário: R$" + aumento);
      }
    }else{
      throw new DepartamentoNaoEncontradoException("Departamento " + sigla + " não encontrado.");
    }
   }
}

public static void listarFuncionarios(){
  System.out.println("Digite a sigla do departamento que você deseja consultar:");
  String sigla = scanner.nextLine();
  
  boolean achou = false;
  for(int i=0; i<departamentos.size(); i++){
   if(sigla.equals(departamentos.get(i).getSigla())){
    achou = true;
    for(Funcionario y: departamentos.get(i).getFuncionarios()){
     System.out.println("Nome do funcionário:" + y.getNome() + "Matrícula:" + y.getMatricula() + "Salário: R$" + y.calcularSalario());
    }
   }
  }

  if(!achou){
   throw new DepartamentoNaoEncontradoException("Departamento " + sigla + "não encontrado");
  }
  
  
}

public static void listTotal(){
   
   for(int i=0; i<departamentos.size(); i++){
      System.out.print("Departamento:\n" + departamentos.get(i).getNome() + "\nLista de funcionários:\n");
       
      for(Departamento y: departamentos){
         
         System.out.println("Número de funcionários:" + y.getFuncionarios().size());
 
         double soma_salarios = 0;
         
         for(Funcionario x: y.getFuncionarios()){
            soma_salarios += y.getFuncionarios().get(i).calcularSalario();
         }

         System.out.println("Valor total da folha de pagamento: R$" + soma_salarios);
         
      }
   } 
}

public static void folhaPagamento(){
   double soma_salarios = 0;

   for(int i=0; i<departamentos.size(); i++){  
      for(Funcionario y: departamentos.get(i).getFuncionarios()){
         System.out.println("Nome:" + y.getNome() + "\nSalário: R$" + y.calcularSalario());
         soma_salarios += y.calcularSalario();
      }
   }

   System.out.println("Total geral em saláriso: R$" + soma_salarios);
}
}