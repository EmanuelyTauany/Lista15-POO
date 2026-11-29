import java.util.Scanner;
import java.util.ArrayList;

public class Teste {
    
    public static Scanner scanner = new Scanner(System.in);
    public static ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    public static void main (String[] args){
        
        int resp;
        do{

          System.out.print("MENU : Clientes\n1. Registrar novo pagamento\n2. Listar todos os pagamentos registrados de um cliente\n3. Exibir o cliente com maior volume compras realizadas\n4. Cadastrar cliente\n0. Sair\nR=");
          resp = scanner.nextInt();
          scanner.nextLine();

          switch(resp){
            
            case 1:
             registrarPagamento();
             break;
            
            case 2:
             listarPagamentos();
             break;
            
            case 3:
             exibirMVCompras();
             break;
            
            case 4:
             cadastrarCliente();
             break;

            case 0:
             break;

            default:
             System.out.println("Opção inválida! Digite novamente!");
             break;
          }
             
        }while(resp != 0);
    }

    
    public static void registrarPagamento(){
       
       System.out.println("Digite o CPF do cliente que realizará o pagamento:");
       String cpf = scanner.nextLine();
       
       boolean achou = false;

       for(int i=0; i<clientes.size(); i++){
          
        if(cpf.equals(clientes.get(i).getCPF())){
          System.out.println("Cadastro de pagamento:\n");
          System.out.println("Digite o código de transação:");
          String codigo_transacao = scanner.nextLine();
          double valor_compra = 0;
          
          
          do{
            try{
              System.out.println("Digite o valor da compra, em reais:");
              valor_compra = scanner.nextDouble();
          
              if(valor_compra <= 0){
               throw new ValorInvalidoException("Compra com valor inválido! Digite novamente!");
              }
            
          }catch(ValorInvalidoException e){
             System.out.println(e.getMessage());
          
          }

          }while(valor_compra <= 0);
          
          scanner.nextLine();
          System.out.println("Digite a data de pagamento:");
          String data_pagamento = scanner.nextLine();

          System.out.println("Digite o tipo de pagamento você deseja realizar:\n1. Pagamento no Cartão\n2. Pagamento no Pix\n3. Pagamento no Boleto");
          int tipo_p = scanner.nextInt();

          if(tipo_p == 1){
            System.out.println("Digite a quantidade de parcelas de pagamento:");
            int quant_parcelas = scanner.nextInt();
            
            PagamentoCartao pag_card = new PagamentoCartao(codigo_transacao, valor_compra, data_pagamento, quant_parcelas);
            clientes.get(i).getPagamentos().add(pag_card);
          }
       
          if(tipo_p == 2){
           PagamentoPix pag_pix = new PagamentoPix(codigo_transacao, valor_compra, data_pagamento);
           clientes.get(i).getPagamentos().add(pag_pix);
          
          }
        
          if(tipo_p == 3){
        
          System.out.println("Digite a quantidade de dias para pagamento:");
          int quant_dias = scanner.nextInt();
          
          PagamentoBoleto pag_bo = new PagamentoBoleto(codigo_transacao, valor_compra, data_pagamento, quant_dias);
          clientes.get(i).getPagamentos().add(pag_bo);
          
          }

            achou = true;

          break;
        } 

       }   

       if(!achou){
        System.out.println("O CPF digitado não corresponde a nenhum cliente cadastrado.");
       }else{
        System.out.println("Pagamento realizado com sucesso!");
       }
    }

    public static void listarPagamentos(){
       System.out.println("Digite qual nome do cliente que você deseja ver os pagamentos:");
       String nome = scanner.nextLine();

       System.out.print("\n");

       int cont = 1;
       for(int i=0; i<clientes.size(); i++){
          if(nome.equals(clientes.get(i).getNome())){
            
            if(clientes.get(i).getPagamentos().isEmpty()){
             System.out.println("Nenhum pagamento cadastrado.");

            }

            for(Pagamento y: clientes.get(i).getPagamentos()){
              
              System.out.println("Pagamento " + (cont) + ":\nCódigo de transação: " + y.getCodTrans() + "\nValor da compra: R$" + y.getValorCompra() + "\nData de pagamento: " + y.getDataPag() + "\n");
              cont++;
            } 
          }
       }
       
    }

    public static void exibirMVCompras(){
      double maior = 0;
      String cli_m = " ";

      for(int i=0; i<clientes.size(); i++){
       double soma_pags = 0;
       for(Pagamento p: clientes.get(i).getPagamentos()){
          soma_pags += p.calcularValorFinal();
       }

       if(soma_pags > maior){
         maior = soma_pags;
         cli_m = clientes.get(i).getNome();
       }    
      }

      System.out.println("O cliente com maior volume de compras realizadas foi: " + cli_m);
    
    }

    public static void cadastrarCliente(){
      System.out.println("Cadastro de cliente:\n");
      System.out.println("Digite o nome do cliente a ser cadastrado:");
      String nome = scanner.nextLine();
      
      String cpf = " ";
      int contador = 0;

      do{

      try{
       System.out.println("Digite o CPF do cliente:");
       cpf = scanner.nextLine().replaceAll("\\D", "");
        
        for(int i = 0; i< cpf.length(); i++){
         if(Character.isDigit(cpf.charAt(i))){
           contador++;
         }
        }

       if(contador != 11){
        throw new CpfInvalidoException("O CPF digitado é inválido! Digite novamente!");
       }
       
      }catch(CpfInvalidoException e){
        System.out.println(e.getMessage());
      }
      
      }while(contador != 11);

      Cliente cli = new Cliente(cpf, nome);
      

       try{

        for(int i=0; i<clientes.size();i++){
         if(cli.getCPF().equals(clientes.get(i).getCPF())){
          throw new ClienteDuplicadoException("Erro: o CPF cadastrado já foi cadastrado!");   
         }
        }
        
       } catch(ClienteDuplicadoException e){
         System.out.println(e.getMessage());
       }

       clientes.add(cli);

      System.out.println("Cliente cadastrado com sucesso!");
    }
}