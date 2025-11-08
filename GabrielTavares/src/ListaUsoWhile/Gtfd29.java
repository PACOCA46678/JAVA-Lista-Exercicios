package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD29 -  Contar dígitos de um número");
		System.out.println("**********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número inteiro positivo: ");
			int numOriginal = sc.nextInt();
			
			int num = numOriginal;
			int contagem = 0;

     
			if (num == 0) { 
			    contagem = 1;
			}

      
			while (num > 0) {
			    num = num / 10;
			    contagem++;     
			}

			System.out.println("O número " + numOriginal + " tem " + contagem + " dígitos.");
		}
    }

	}


