package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("******************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD39 - Validar número entre 1 e 5");
		System.out.println("******************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int num;
			
			do {
			    System.out.print("Digite um número entre 1 e 5: ");
			    num = sc.nextInt();
			    
			    
			    if (num < 1 || num > 5) {
			        System.out.println("Valor inválido. O número deve estar entre 1 e 5.");
			    }
			    
			} while (num < 1 || num > 5); 

			System.out.println("Número válido digitado: " + num);
		}
    }

	}


