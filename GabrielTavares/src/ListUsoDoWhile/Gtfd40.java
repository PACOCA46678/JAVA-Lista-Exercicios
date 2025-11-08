package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD40 - Ler números e mostrar o maior (até digitar negativo)");
		System.out.println("**********************************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int num;
			int maior = Integer.MIN_VALUE; 
			
			System.out.println("Digite números. O programa para quando for digitado um número negativo.");
			
			do {
			    System.out.print("Número: ");
			    num = sc.nextInt();
			    
			 
			    if (num >= 0) {
			     
			        if (num > maior) {
			            maior = num; 
			        }
			    }
			    
			} while (num >= 0);

      
			if (maior == Integer.MIN_VALUE) {
			     System.out.println("Nenhum número positivo foi digitado.");
			} else {
			    System.out.println("O maior número POSITIVO digitado foi: " + maior);
			}
		}
   }

	}
	


