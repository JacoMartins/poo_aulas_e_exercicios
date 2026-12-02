package ap1;

public class Questao3 {
	// 3) Escreva um codigo que some todos os elementos de um array de inteiros. (4 esc.)
	
	public static int arraySum(int[] array) {
		int sum = 0;
		
		for (int i : array) sum += i;
		
		return sum;
	}
	
	public static void main(String[] args) {
		int[] integers = {10, 8, 30, 2, 9, -3, 44, 90};
		
		System.out.printf("A soma de todos os inteiros do vetor e %d.", arraySum(integers));
		System.out.println();
	}
}
