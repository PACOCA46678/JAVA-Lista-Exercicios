package GabrielTavares;
import java.util.Scanner;
public class Gtfd05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD05 - Notas e aprovação");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite a nota final do aluno (0 a 100): ");
			double nota = sc.nextDouble();

			if (nota >= 70) {
			    System.out.println("APROVADO!");
			} else if (nota >= 40) {
			    System.out.println("RECUPERAÇÃO.");
			} else {
			    System.out.println("REPROVADO.");
			}
		}
    }
	}
