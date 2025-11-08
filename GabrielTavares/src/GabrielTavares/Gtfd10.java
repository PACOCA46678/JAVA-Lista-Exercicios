package GabrielTavares;
import java.util.Scanner;
public class Gtfd10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD10 - Ano bissexto");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite o ano (ex: 2024): ");
			int ano = sc.nextInt();

			if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
			    System.out.println("O ano " + ano + " É um ano BISSEXTO.");
			} else {
			    System.out.println("O ano " + ano + " NÃO é um ano bissexto.");
			}
		}
    }

	}
