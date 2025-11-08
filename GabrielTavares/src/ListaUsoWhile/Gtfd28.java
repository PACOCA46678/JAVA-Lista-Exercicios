package ListaUsoWhile;

public class Gtfd28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("***********************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD28 -  Soma dos pares entre 1 e 100");
		System.out.println("***********************************************");
		
		int soma = 0;
        int i = 2; 
        
        while (i <= 100) {
            soma += i;
            i += 2; 
        }
        
        System.out.println("A soma de todos os números pares entre 1 e 100 é: " + soma);
    }

	}


