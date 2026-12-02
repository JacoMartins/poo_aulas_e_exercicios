package lista1;

// 6) Dada uma matriz 3x2, gere e exiba sua matriz transposta.

public class lista1questao06 {
	public static void main(String[] args) {
		int[][] matrix = {
			{9, 8},
			{0, 4},
			{7, 2}
		};
		
		int [][] transposedMatrix = {
			{0, 0, 0},
			{0, 0, 0}
		};
				
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				transposedMatrix[j][i] = matrix[i][j];
			}	
		}
		
		for (int[] array : transposedMatrix) {
			for (int item : array) {
				System.out.print(item + " ");
			}
			System.out.println();
		}
	}
}
