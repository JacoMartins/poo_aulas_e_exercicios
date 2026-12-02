package ap1;

public class Questao4 {
	// 4) Escreva uma funcao recursiva que conta quantos digitoas de um numero possui 12345 (ex: tem 5 digitos). (4 esc.)
	
	public static int recursiveDigitCounter(int num) {
		if (num / 10 == 0) return 1;
		return 1 + recursiveDigitCounter(num / 10);
	}
	
	public static void main(String[] args) {
		System.out.println(recursiveDigitCounter(4331));
	}
}
