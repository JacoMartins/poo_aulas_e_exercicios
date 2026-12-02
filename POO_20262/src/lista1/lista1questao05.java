package lista1;

// 5) Calcule e exiba a soma dos elementos da diagonal secundária de uma matriz 3x3.

public class lista1questao05 {
	public static void main(String[] args) {
		int sum = 0;
		
		int[][] matrix3x3 = {
			{9, 8, 8},
			{0, 4, 5},
			{7, 2, 1}
		};
		
		int inverseIndex = matrix3x3[0].length - 1;
		
		for (int i = 0; i < matrix3x3.length; i++) {
			sum += matrix3x3[i][inverseIndex];
			inverseIndex--;
		}
		
		System.out.print(sum);
	}
}
