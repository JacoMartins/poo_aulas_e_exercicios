package lista2.parte2;

public class Questão05 {
//	5. Número Dentro do Intervalo
//	Receba um número e verifique se ele está entre 10 e 20, inclusive. Use operadores lógicos
//	(&&) e relacionais (>=, <=).

	public static String entre10e20(int num) {
		if (num >= 10 && num <= 20) return String.format("O número %d está entre o intervalo de 10 e 20.", num);
		else return String.format("O número %d NÃO está entre o intervalo de 10 e 20.", num);
	}
	
	public static void main(String[] args) {
		System.out.println(entre10e20(21));
	}
}
