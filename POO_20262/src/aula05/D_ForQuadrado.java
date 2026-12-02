package aula05;

import java.util.Scanner;

public class D_ForQuadrado {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Insira o tamanho desejado para o quadrado: ");
		int sqr_size = scanner.nextInt();

		scanner.close();
		
		for (int i = 0; i < sqr_size; i++) {
			for (int j = 0; j < sqr_size; j++) {
				System.out.print("*");
			}
			System.out.print("\n");
		}
	}
}
