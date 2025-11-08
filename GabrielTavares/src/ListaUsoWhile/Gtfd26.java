package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD25 -  Número primo com while.");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número inteiro (> 1): ");
			int num = sc.nextInt();
			
			boolean ehPrimo = true;
			int i = 2;

			if (num <= 1) {
			    ehPrimo = false;
			} else {
			    
			    while (i < num) { 
			        if (num % i == 0) {
			            ehPrimo = false;
			            break;
			        }
			        i++;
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


