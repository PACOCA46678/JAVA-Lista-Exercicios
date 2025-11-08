package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("******************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD38 - Confirmar saída com 's'");
		System.out.println("******************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			String continuar;
			
			do {
			
			    System.out.println("Executando o programa...");
			    
			    System.out.print("Deseja SAIR? (s/n): ");
			   
			    continuar = sc.next().toLowerCase(); 
			    
			} while (!continuar.equals("s"));
		}
        System.out.println("Saída confirmada.");
    }

	}


