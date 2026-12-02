package lista1;

// 4) Calcule e exiba a soma dos elementos da diagonal principal de uma matriz 3x3.

public class lista1questao04 {
	public static void main(String[] args) {
		int sum = 0;
		int[][] matrix3x3 = {
			{9, 8, 8},
			{0, 4, 5},
			{7, 2, 1}
		};
		
		for (int i = 0; i < matrix3x3.length; i++) {
			for (int j = 0; j < matrix3x3[i].length; j++) {
				if (j == i) sum += matrix3x3[i][j];
			}
		}
		
		System.out.print(sum);
	}
}
