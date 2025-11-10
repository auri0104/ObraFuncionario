package fag;
import java.util.Scanner;
public class Principal {

	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
       
		ObraFuncionarios sistema = new ObraFuncionarios();
		int opc;
		
		do {
      System.out.println("Sistema construtora");
      System.out.println("1- Menu funcionarios");
      System.out.println("2- Menu Construcoes");	
      System.out.println("3-Vincular funcionarios e construcao");	
      System.out.println("4- Listar funcionario de uma construcao");	
      System.out.println("5-Listar obra de un funcionario");
      System.out.println("0- Sair do sistema");
      System.out.println("Entre com a sua opcao");
      opc = scanner.nextInt();
    	  scanner.nextLine();
    	  
    	  if(opc == 1) {
    		 sistema.menuFuncionario();
    	  }
    	  else if(opc == 2) {
    		 sistema.menuObra();
    	  }
    	  else if(opc == 3) {
     		 sistema.juntarFuncionarioObra();
     	  }
    	  else if(opc == 4) {
     		 sistema.listarFuncionariosPorConstrucao();
     	  }
    	  else if(opc == 5) {
     		 sistema.listarConstrucoesPorFuncionario();
     	  }
    	  else if(opc == 0) {
      		System.out.println("Saindo do sistema");
      	  break;
      	  }
    	  else {
    		  System.out.println("Opcao inválida");
    	  }
    	  
		}while(opc != 0 );
		
		scanner.close();
	
	}

}
