package GabrielTavares;
import java.util.Scanner;
public class Gtfd06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD06 - Multiplo de 3 3/ou 5");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número: ");
			int num = sc.nextInt();

			if (num % 3 == 0 && num % 5 == 0) {
			    System.out.println("Múltiplo de 3 E de 5 (Múltiplo de 15).");
			} else if (num % 3 == 0) {
			    System.out.println("Múltiplo APENAS de 3.");
			} else if (num % 5 == 0) {
			    System.out.println("Múltiplo APENAS de 5.");
			} else {
			    System.out.println("Não é múltiplo de 3 nem de 5.");
			}
		}
    }

	}


