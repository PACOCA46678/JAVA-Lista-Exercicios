package ListaUsoFor;

public class Gtfd17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*************************************************");
		System.out.println("* Aluno: Gabriel Tavares Froes Dias - 0025413");
		System.out.println("* Classe GTFD17 - Quadrado dos números de 1 a 10.");
		System.out.println("*************************************************");
		
		System.out.println("Número | Quadrado");
        System.out.println("-------|---------");
        
        for (int i = 1; i <= 10; i++) {
            int quadrado = i * i;
            System.out.printf("%5d  | %d\n", i, quadrado); // Usando printf para formatação
        }
    }

	}
