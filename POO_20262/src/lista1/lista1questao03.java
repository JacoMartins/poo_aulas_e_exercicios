package lista1;

// 3) Encontre e exiba o maior elemento presente em uma matriz 3x3.

public class lista1questao03 {
	public static void main(String[] args) {
		int max = 0;
		int[][] matrix3x3 = {
			{9, 12, 8},
			{0, 4, 5},
			{7, 2, -49}
		};		
			
		for (int[] i : matrix3x3) {
			for (int j : i) {
				if (j > max) max = j;
			}			
		}
		
		System.out.print(max);
	}
}
