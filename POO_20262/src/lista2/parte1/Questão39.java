package lista2.parte1;

public class Questão39 {
//	39. Crie um programa que usa um enum Estacao (PRIMAVERA, VERAO, OUTONO, INVERNO) e imprime uma mensagem diferente para cada estação usando switch-case.

	public enum Estação {
		PRIMAVERA,
		VERÃO,
		OUTONO,
		INVERNO
	}
	
	public static void imprimirEstação(Estação estação) {
		switch (estação) {
			case PRIMAVERA:
				System.out.println("É primavera!"); 
				break;
			case VERÃO:
				System.out.println("É verãp!"); 
				break;
			case OUTONO:
				System.out.println("É outono!"); 
				break;
			case INVERNO:
				System.out.println("É inverno!"); 
				break;
		}
	}
	
	public static void main(String[] args) {
		imprimirEstação(Estação.OUTONO);
	}
}
