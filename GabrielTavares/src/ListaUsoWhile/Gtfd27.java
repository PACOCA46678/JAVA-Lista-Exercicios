package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD27 -  Quantidade de números ímpares digitados");
		System.out.println("**********************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int contador = 1;
			int impares = 0; 
			
			System.out.println("Digite 10 números inteiros.");

			while (contador <= 10) {
			    System.out.print("Digite o " + contador + "º número: ");
			    int num = sc.nextInt();
			    
			   
			    if (num % 2 != 0) {
			        impares++;
			    }
			    
			    contador++;
			}

			System.out.println("\nDos 10 números digitados, " + impares + " são ímpares.");
		}
    }

		
		
	}


