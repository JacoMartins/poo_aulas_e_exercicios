package lista1;

// 9) Verifique se uma matriz 3x3 é simétrica (ou seja, é igual à sua transposta) e exiba o resultado.

public class lista1questao09 {
	public static void main(String[] args) {
		int[][] matrix = {
			{4, 2, 4},
			{2, 3, 7},
			{4, 7, 9},
		};
		boolean symmetrical_matrix = true;
		
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				if (
					i == 0 && j == 0 ||
					i == matrix[i].length - 1 && j == matrix[j].length - 1
				) continue;
				
				if (matrix[i][j] != matrix[j][i]) {
					symmetrical_matrix = false;
					
				}
			}
		}
		
		if (symmetrical_matrix) System.out.println("A matriz é simétrica.");
		else System.out.println("A matriz não é simétrica.");
	}
}
