package ListaUsoWhile;
import java.util.Scanner;
public class Gtfd30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("**********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD30 -  Menu até escolher sair");
		System.out.println("**********************************************");
		
		Scanner sc = new Scanner(System.in);
        int opcao = 0;
        
        System.out.println("--- Sistema de Demonstração ---");

        while (opcao != 4) { 
            
           
            System.out.println("\n*** MENU ***");
            System.out.println("1. Visualizar Dados");
            System.out.println("2. Editar Perfil");
            System.out.println("3. Configurações");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            
            if (sc.hasNextInt()) { 
                opcao = sc.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                sc.nextLine(); 
                continue; 
            }

         
            switch (opcao) {
                case 1:
                    System.out.println("Visualizando dados...");
                    break;
                case 2:
                    System.out.println("Abrindo editor de perfil...");
                    break;
                case 3:
                    System.out.println("Acessando configurações...");
                    break;
                case 4:
                    System.out.println("Saindo do sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        sc.close();
    }

	}


