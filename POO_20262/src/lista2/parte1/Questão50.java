package lista2.parte1;

public class Questão50 {
//	50. Use o operador ternário para verificar se um número é par ou ímpar e atribua o resultado a uma String.

	public static String éPar(int num) {
		return num % 2 == 0 ? String.format("O número %d é par.", num) : String.format("O número %d é ímpar.", num);
	}
	
	public static void main(String[] args) {
		System.out.println(éPar(15));
	}
}
