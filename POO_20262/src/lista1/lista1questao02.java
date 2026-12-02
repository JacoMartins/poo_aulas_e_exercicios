package lista1;

// 2) Calcule e exiba a soma de todos os elementos de uma matriz 3x3.

public class lista1questao02 {
	public static void main(String[] args) {
		int[][] matrix3x3 = {
			{9, 8, 8},
			{0, 4, 5},
			{7, 2, 1}
		};
		
		int sum = 0;
			
		for (int[] i : matrix3x3) {
			for (int j : i) {
				sum += j;
			}
		}
		
		System.out.println(sum);
	}
}
