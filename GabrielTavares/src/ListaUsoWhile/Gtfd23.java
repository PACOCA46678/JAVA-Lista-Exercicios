package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD23 - Senha correta");
		System.out.println("*********************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
			String senhaCorreta = "0025413"; // A senha definida no exercício anterior
			String senhaDigitada = "";

			System.out.println("--- Login ---");
			
      
			while (!senhaDigitada.equals(senhaCorreta)) { 
			    System.out.print("Digite a senha: ");
			    senhaDigitada = sc.nextLine();
			    
			    if (!senhaDigitada.equals(senhaCorreta)) {
			        System.out.println("Senha incorreta. Tente novamente.");
			    }
			}
		}
        System.out.println("Acesso liberado! Senha correta.");
    }

	}
