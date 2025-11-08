package ListUsoDoWhile;
import java.util.Scanner; 
public class Gtfd35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD35 - Número positivo obrigatório");
		System.out.println("**********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			int num;
			
			do {
			    System.out.print("Digite um número positivo: ");
			    num = sc.nextInt();
			    
			    if (num <= 0) {
			        System.out.println("O número deve ser maior que zero. Tente novamente.");
			    }
			} while (num <= 0); 

			System.out.println("Número positivo aceito: " + num);
		}
    }
	}

 