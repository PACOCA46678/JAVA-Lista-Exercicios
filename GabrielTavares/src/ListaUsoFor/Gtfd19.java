package ListaUsoFor;
import java.util.Scanner;
public class Gtfd19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD19 - Verificar se um número é primo");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número inteiro: ");
			int num = sc.nextInt();
			
			boolean ehPrimo = true;

			if (num <= 1) {
			    ehPrimo = false;
			} else {

			    for (int i = 2; i < num; i++) {
			        if (num % i == 0) {
			            ehPrimo = false; 
			            break; 
			        }
			    }
			}

			if (ehPrimo) {
			    System.out.println(num + " é um número PRIMO.");
			} else {
			    System.out.println(num + " não é um número primo.");
			}
		}
    }

	}

