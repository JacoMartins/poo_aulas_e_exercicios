package lista1;

import java.util.Scanner;

// 7) Leia 9 números do usuário, preencha uma matriz 3x3 e exiba a matriz preenchida.

public class lista1questao07 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int matrix[][] = {
				{0, 0, 0},
				{0, 0, 0},
				{0, 0, 0}
		};
		
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				System.out.printf("Insira um valor para a linha %d, coluna %d da matriz 3x3: ", i + 1, j + 1);
				matrix[i][j] = scanner.nextInt();
			}
		}
		
		scanner.close();
		
		for (int[] array : matrix) {
			for (int item : array) {
				System.out.print(item + " ");
			}
			System.out.println();
		}
	}
}
