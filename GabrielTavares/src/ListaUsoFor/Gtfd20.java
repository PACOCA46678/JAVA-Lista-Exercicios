package ListaUsoFor;
import java.util.Scanner;
public class Gtfd20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD20 - Números de Fibonacci (n termos)");
		System.out.println("*************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Quantos termos da sequência de Fibonacci você deseja? ");
			int n = sc.nextInt();

			int a = 0; 
			int b = 1; 

			System.out.print("Sequência de Fibonacci com " + n + " termos: ");

			for (int i = 0; i < n; i++) {
			    if (i == 0) {
			        System.out.print(a);
			    } else if (i == 1) {
			        System.out.print(", " + b);
			    } else {
			        int proximo = a + b;
			        System.out.print(", " + proximo);
			        a = b;
			        b = proximo; 
			    }
			}
		}
        System.out.println(); 
    }
	}

