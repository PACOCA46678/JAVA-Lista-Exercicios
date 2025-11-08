package GabrielTavares;
import java.util.Scanner;
public class Gtfd09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD09 - Ordem crescente (três números)");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite o 1º número: ");
			int n1 = sc.nextInt();
			System.out.print("Digite o 2º número: ");
			int n2 = sc.nextInt();
			System.out.print("Digite o 3º número: ");
			int n3 = sc.nextInt();

			String resultado;

			if (n1 <= n2 && n2 <= n3) {
			    resultado = n1 + ", " + n2 + ", " + n3; 
			} else if (n1 <= n3 && n3 <= n2) {
			    resultado = n1 + ", " + n3 + ", " + n2; 
			} else if (n2 <= n1 && n1 <= n3) {
			    resultado = n2 + ", " + n1 + ", " + n3; 
			} else if (n2 <= n3 && n3 <= n1) {
			    resultado = n2 + ", " + n3 + ", " + n1; 
			} else if (n3 <= n1 && n1 <= n2) {
			    resultado = n3 + ", " + n1 + ", " + n2; 
			} else { // n3 <= n2 && n2 <= n1
			    resultado = n3 + ", " + n2 + ", " + n1; 
			}

			System.out.println("Números em ordem crescente: " + resultado);
		}
    }
	}