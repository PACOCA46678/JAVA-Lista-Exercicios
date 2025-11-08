package ListaUsoFor;
import java.util.Scanner;
public class Gtfd12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD12 - Tabuada de um número");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número para ver a tabuada: ");
			int num = sc.nextInt();
			
			System.out.println("\n--- Tabuada do " + num + " ---");
			
			for (int i = 1; i <= 10; i++) {
			    int resultado = num * i;
			    System.out.println(num + " x " + i + " = " + resultado);
			}
		}
    }

	}
