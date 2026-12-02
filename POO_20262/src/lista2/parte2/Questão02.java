package lista2.parte2;

public class Questão02 {
//	2. Calculadora de Média
//	Receba três números do usuário e calcule a média aritmética. Use operadores aritméticos
//	(+, /) para fazer o cálculo.

	public static double média(int a, int b, int c) {
		return (a + b + c) / 3;
	}
	
	public static void main(String[] args) {
		System.out.println(média(8, 8, 8));
	}
}
