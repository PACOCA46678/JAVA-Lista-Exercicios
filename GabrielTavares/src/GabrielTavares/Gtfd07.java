package GabrielTavares;
import java.util.Scanner;
public class Gtfd07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD07 - Triângulo válido");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite o lado A: ");
			int a = sc.nextInt();
			System.out.print("Digite o lado B: ");
			int b = sc.nextInt();
			System.out.print("Digite o lado C: ");
			int c = sc.nextInt();

			if (a + b > c && a + c > b && b + c > a) {
			    System.out.print("Os lados FORMAM um triângulo do tipo: ");
			    if (a == b && b == c) {
			        System.out.println("Equilátero (todos os lados iguais).");
			    } else if (a == b || a == c || b == c) {
			        System.out.println("Isósceles (dois lados iguais).");
			    } else {
			        System.out.println("Escaleno (todos os lados diferentes).");
			    }
			} else {
			    System.out.println("Os lados NÃO formam um triângulo.");
			}
		}
    }
	}

