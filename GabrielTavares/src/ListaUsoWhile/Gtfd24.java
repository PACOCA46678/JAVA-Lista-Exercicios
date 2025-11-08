package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD24 -  Verificar se um número é positivo.");
		System.out.println("*****************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int num = 0; 
			
      
			while (num <= 0) { 
			    System.out.print("Digite um número positivo: ");
			    num = sc.nextInt();
			    
			    if (num <= 0) {
			        System.out.println("Número não é positivo. Tente novamente.");
			    }
			}

			System.out.println("Número positivo aceito: " + num);
		}
    }

	}


