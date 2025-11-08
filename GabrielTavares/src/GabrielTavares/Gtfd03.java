package GabrielTavares;
import java.util.Scanner;
public class Gtfd03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD03 - Maior de dois números");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite o primeiro número (A): ");
			int a = sc.nextInt();
			System.out.print("Digite o segundo número (B): ");
			int b = sc.nextInt();

			if (a > b) {
			    System.out.println("O número A (" + a + ") é o maior.");
			} else if (b > a) {
			    System.out.println("O número B (" + b + ") é o maior.");
			} else {
			    System.out.println("Os números são iguais.");
			}
		}
    }
	}

