package GabrielTavares;
import java.util.Scanner;
public class Gtfd08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD08 - login simples");
		System.out.println("*********************************************");
		
Scanner sc = new Scanner(System.in);
        
        
        String usuarioCorreto = "Gabriel Tavares Froes Dias";
        String senhaCorreta = "0025413"; 

        System.out.println("--- Teste de Login ---");
        System.out.print("Digite o nome de usuário: ");
        
        String usuario = sc.nextLine(); 
        
        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();

        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido! Bem-vindo(a) " + usuario + ".");
        } else {
            System.out.println("Erro: Usuário ou senha inválidos.");
        }
        
        sc.close();
    }
}

