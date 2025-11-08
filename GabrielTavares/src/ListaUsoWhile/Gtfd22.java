package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD22 - Soma de números até digitar zero");
		System.out.println("**************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int soma = 0;
			int num = -1;

			System.out.println("Digite números para somar. Digite 0 para encerrar.");
			
			while (num != 0) { 
			    System.out.print("Número: ");
			    num = sc.nextInt();
			    soma += num; 
			}

			System.out.println("Soma total dos números digitados (incluindo o 0 final): " + soma);
		}
    }

	}


