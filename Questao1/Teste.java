import java.util.ArrayList;
import java.util.Scanner;

public class Teste {
    
   public static ArrayList<Departamento> departamentos = new ArrayList<Departamento>(); 
   public static Scanner scanner = new Scanner(System.in);

    public static void main (String args[]){

    int resp; 

    do{
      System.out.print("\nMENU: Departamentos\n1. Cadastrar novo departamento\n2. Cadastrar novo funcionário\n3. Aplicar aumento aos funcionários de um departamento\n4. Listar funcionários de um departamento\n5. Listar departamentos, número de funcionarios e o valor total da folha de pagamento\n6. Exibir a folha de pagamento\n0. Sair\nR=");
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

   System.out.println("Departamento cadastrado com sucesso!");

}

public static void cadastrarFuncionario(){
   
   System.out.println("Digite a sigla do departamento que você deseja adicionar o novo funcionário:");
   String sigla = scanner.nextLine();
   
   try{
   
   boolean achou = false;

   for(int i=0; i<departamentos.size(); i++){  

      if(sigla.equals(departamentos.get(i).getSigla())){
         
         achou = true;

         System.out.println("Digite a matrícula do funcionário:");
         String matricula = scanner.nextLine();
         System.out.println("Digite o nome do funcionário:");
         String nome = scanner.nextLine();
         
         double salario_b = 0;
         
         do{

         try{
                    
          System.out.println("Digite o salário base do funcionário, em reais:");
         
          salario_b = scanner.nextDouble();
         
         if(salario_b < 0){
           throw new ValorInvalidoException("Valor salarial inválido!");
         }
         
         }catch(ValorInvalidoException e){
          System.out.println(e.getMessage());
         }
         
         }while(salario_b < 0);

         int opc;

         do{
         System.out.print("Digite qual tipo de funcionário você deesja cadastrar:\n1. Gerente\n2. Assistente Administrativo\n3. Estagiário\nR= ");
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
      } 

      
   }

   if(!achou){
      throw new DepartamentoNaoEncontradoException("Departamento " + sigla + " não encontrado!");
   }
   
   }catch(DepartamentoNaoEncontradoException e){
         System.out.println(e.getMessage());
   }
}

public static void aplicarAumentos(){
   System.out.println("Digite aqui a sigla do departamento que você deseja aumentar os salários:");
   String sigla = scanner.nextLine();
    
   try{
    boolean achou = false;
    
    for(int i=0; i<departamentos.size(); i++){

    if(sigla.equals(departamentos.get(i).getSigla())){
       Departamento dp_escolhido = departamentos.get(i);
       achou = true;   
       System.out.println("\nFuncionários afetados:");
       
       for(int y=0; y<dp_escolhido.getFuncionarios().size(); y++){
         double aumento = dp_escolhido.getFuncionarios().get(y).aplicarAumento();
         System.out.println("\nNome do funcionário: " + dp_escolhido.getFuncionarios().get(y).getNome() + "\nAumento de salário: R$" + aumento);
       }

     }
    
    }
    
    if(!achou){
      throw new DepartamentoNaoEncontradoException("Departamento " + sigla + " não encontrado.");
    }

   }catch(DepartamentoNaoEncontradoException e){
      System.out.println(e.getMessage());
   
   }  
 
}

public static void listarFuncionarios(){
  System.out.println("Digite a sigla do departamento que você deseja consultar:");
  String sigla = scanner.nextLine();

  try{

   boolean achou = false;

   for(int i=0; i<departamentos.size(); i++){
     if(sigla.equals(departamentos.get(i).getSigla())){
      achou = true;
     for(Funcionario y: departamentos.get(i).getFuncionarios()){
     System.out.println("\nNome do funcionário:\n" + y.getNome() + "\nMatrícula:" + y.getMatricula() + "\nSalário: R$" + y.calcularSalario());
    }
   }
   }
   if(!achou){
     throw new DepartamentoNaoEncontradoException("Departamento " + sigla + " não encontrado.");
   } 
   
  }catch(DepartamentoNaoEncontradoException e){
     System.out.println(e.getMessage());
  }
  
}

public static void listTotal(){
   
   System.out.println("Listagem total da empresa:");

   for(int i=0; i<departamentos.size(); i++){
       
         Departamento y = departamentos.get(i);
 
         double soma_salarios = 0;
         
         for(Funcionario x: y.getFuncionarios()){
            soma_salarios += x.calcularSalario();
         }

         System.out.println("\nDepartamento: " + y.getNome() + "\nSigla: " + y.getSigla() + "\nNúmero de funcionários: " + y.getFuncionarios().size() + "\nValor total da folha de pagamento: R$" + soma_salarios);
         
   } 
}

public static void folhaPagamento(){
   double soma_salarios = 0;

   for(int i=0; i<departamentos.size(); i++){  
      for(Funcionario y: departamentos.get(i).getFuncionarios()){
         System.out.println("\nNome:" + y.getNome() + "\nSalário: R$" + y.calcularSalario());
         soma_salarios += y.calcularSalario();
      }
   }

   System.out.println("\nTotal geral em salário: R$" + soma_salarios);
 }
}