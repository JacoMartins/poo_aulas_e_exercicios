package lista2.parte2;

public class Questão10 {
//	10. Calculadora Básica
//	Peça dois números e um operador (+, -, *, /) ao usuário. Implemente uma calculadora que, 
//	com base no operador fornecido, realize a operação correspondente e exiba o resultado.
	
	public static double calculadora(double num1, double num2, String operador) {
		switch (operador) {
			case "+": return num1 + num2;
			case "-": return num1 - num2;
			case "*": return num1 * num2;
			case "/": return num1 / num2;
			default: {
				System.out.println("[ERRO] Operação inválida.");
				return 0.0;
			}
		}
	}
	
	public static void main(String[] args) {
		System.out.println(calculadora(4, 8, "*"));
	}
}
