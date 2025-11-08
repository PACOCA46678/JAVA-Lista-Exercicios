package GabrielTavares;
import java.util.Scanner;
public class Gtfd01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD01 - Número positivo ou negativo");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número: ");
			int num = sc.nextInt();

			if (num > 0) {
			    System.out.println("Número positivo");
			} else if (num < 0) {
			    System.out.println("Número negativo");
			} else {
			    System.out.println("Número zero");
			}
		}

    } 

	}

