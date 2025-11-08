package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("******************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD37 - Soma até o número ser Múltiplo de 10");
		System.out.println("******************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int soma = 0;
			int num;
			
			System.out.println("Digite números para somar. Digite um múltiplo de 10 para encerrar.");
			
			do {
			    System.out.print("Número: ");
			    num = sc.nextInt();
			    
			    soma += num; 
			    
			} while (num % 10 != 0); 

			System.out.println("Número múltiplo de 10 digitado. Soma total: " + soma);
		}
    }

	}

