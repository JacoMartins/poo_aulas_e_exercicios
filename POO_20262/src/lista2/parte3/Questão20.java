package lista2.parte3;

public class Questão20 {
//	20. Gerador de Tabuada (Função Recursiva)
//	Escreva uma função recursiva que imprime a tabuada de um número de 1 a 10 (sem usar loops).
	
	enum Operação {
		MAIS,
		MENOS,
		MULTIPLICADO_POR,
		DIVIDIDO_POR
	}
	
	public static void tabuadaRec(int numero, Operação operação, int operando) {
		if (operando > 10) {
			System.out.printf("Fim da tabuada (Operando vai de 1 a 10). %d %s n.\n", numero, operação);
			return;
		}

		double resultado = 0;
		String sinal = "";
		
		switch (operação) {
			case MAIS: {
				sinal = "+";
				resultado = numero + operando;
				break;
			}
			case MENOS: {
				sinal = "-";
				resultado = numero - operando;
				break;
			}
			case MULTIPLICADO_POR: {
				sinal = "×";
				resultado = numero * operando;
				break;
			}
			case DIVIDIDO_POR: {
				sinal = "÷";
				resultado = (double) numero / operando;
				break;
			}
		}
		
		if (operação.equals(Operação.DIVIDIDO_POR))
		    System.out.printf("%d %s %d = %.2f\n", numero, sinal, operando, resultado);
		else
		    System.out.printf("%d %s %d = %.0f\n", numero, sinal, operando, resultado);
		
		tabuadaRec(numero, operação, operando + 1);
	}
	
	// method overload
	public static void tabuadaRec(int numero, Operação operação) {
	    tabuadaRec(numero, operação, 1);
	}
	
	public static void main(String[] args) {
		tabuadaRec(9, Operação.MULTIPLICADO_POR);
	}
}
