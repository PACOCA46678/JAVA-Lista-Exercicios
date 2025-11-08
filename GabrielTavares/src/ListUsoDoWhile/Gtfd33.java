package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD33 - . Menu com opção de sair");
		System.out.println("**********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int opcao;
			
			do {
			 
			    System.out.println("\n*** MENU ***");
			    System.out.println("1 - Mensagem");
			    System.out.println("2 - Sair");
			    System.out.print("Escolha uma opção: ");
			    
			   
			    if (sc.hasNextInt()) {
			        opcao = sc.nextInt();
			        sc.nextLine();
			    } else {
			        System.out.println("Entrada inválida. Digite 1 ou 2.");
			        sc.nextLine();
			        opcao = 0; 
			    }

			    if (opcao == 1) {
			        System.out.println("Você escolheu a Mensagem!");
			    } else if (opcao != 2) {
			        System.out.println("Opção inválida. Tente novamente.");
			    }
			    
			} while (opcao != 2);
		}
        System.out.println("Programa encerrado.");
    }

	}