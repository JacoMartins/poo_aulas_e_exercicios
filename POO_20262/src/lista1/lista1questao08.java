package lista1;

// 8) Multiplique todos os elementos de uma matriz 2x3 por um valor fixo (ex: 2) e exiba o resultado.

public class lista1questao08 {
	public static void main(String[] args) {
		int[][] matrix = {
			{9, 8},
			{0, 4},
			{7, 2}
		};
		
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				matrix[i][j] = matrix[i][j] * 2;
			}	
		}
		
		for (int[] array : matrix) {
			for (int item : array) {
				if (item < 10) System.out.print(" ");
				System.out.print(item + "  ");
			}
			System.out.println();
		}
	}
}
