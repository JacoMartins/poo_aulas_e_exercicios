package lista1;

// 1) Crie e imprima uma matriz 3x3 com valores inteiros de sua escolha.

public class lista1questao01 {
	public static void main(String[] args) {
		int[][] matrix3x3 = {
			{9, 8, 8},
			{0, 4, 5},
			{7, 2, 1}
		};
		
		for (int[] i : matrix3x3) {
			for (int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}
}
