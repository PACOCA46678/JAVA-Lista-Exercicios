package ListaUsoFor;
import java.util.Scanner;
public class Gtfd15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD15 - Fatorial de um número");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número para calcular o fatorial: ");
			int num = sc.nextInt();
			
      
			long fatorial = 1; 
			
			
			for (int i = num; i >= 1; i--) {
			    fatorial = fatorial * i;
			}
			
			System.out.println("O fatorial de " + num + " é: " + fatorial);
		}
        //funciona melhor só ate o 20
    }
}
