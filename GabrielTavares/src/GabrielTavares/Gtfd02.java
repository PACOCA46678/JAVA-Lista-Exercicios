package GabrielTavares;
import java.util.Scanner;
public class Gtfd02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD02 - Par ou Ímpar");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número inteiro: ");
			int num = sc.nextInt();

			if (num % 2 == 0) {
			    System.out.println("O número " + num + " é PAR.");
			} else {
			    System.out.println("O número " + num + " é ÍMPAR.");
			}
		}
    }

	}

