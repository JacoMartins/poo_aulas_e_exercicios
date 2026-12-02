package lista1;

// 10) Some duas matrizes 2x3 de valores inteiros e exiba a matriz resultante.

public class lista1questao10 {
	public static void main(String[] args) {
		int[][] m1 = {
			{9, 8},
			{0, 4},
			{7, 2}
		};
		
		int[][] m2 = {
			{3, 3},
			{32, 6},
			{13, 21}
		};
		
		int[][] mr = {
			{0, 0},
			{0, 0},
			{0, 0}
		};
		
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m1[i].length; j++) {
				mr[i][j] = m1[i][j] + m2[i][j];
				System.out.printf("%d ", mr[i][j]);
			}	
			System.out.println();
		}
		
	}
}
