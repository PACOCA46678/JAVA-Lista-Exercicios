package ListUsoDoWhile;
import java.util.Scanner;
public class Gtfd34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD34 - Pedir senha até acertar");
		System.out.println("**********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			String senhaCorreta = "0025413";
			String senhaDigitada;
			
			do {
			    System.out.print("Digite a senha (Dica: 1111): ");
			    senhaDigitada = sc.nextLine();
			    
			    if (!senhaDigitada.equals(senhaCorreta)) {
			        System.out.println("Senha incorreta. Tente novamente.");
			    }
			    
			} while (!senhaDigitada.equals(senhaCorreta)); 
		}
        System.out.println("Acesso liberado!");
    }

		
	}


