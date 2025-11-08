package GabrielTavares;
import java.util.Scanner;
public class Gtfd04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD04 - Pode votar");
		System.out.println("*********************************************");

		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite sua idade: ");
			int idade = sc.nextInt();

			if (idade < 16) {
			    System.out.println("Proibido votar.");
			} else if (idade >= 18 && idade <= 70) {
			    System.out.println("Voto OBRIGATÓRIO.");
			} else {
			    System.out.println("Voto FACULTATIVO.");
			}
		}
    }
}

