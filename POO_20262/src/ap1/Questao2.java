package ap1;

import java.util.Scanner;

public class Questao2 {
	// 2) Escreva uma funcao que recebe tres numeros e retorna o maior deles. (4 esc.)
	
	public static int maxNum(int a, int b, int c) {
		int max = a;
		
		if (b > a) max = b;
		if (c > a) max = c;
		
		return max;
	}
	
	public static void main(String[] args) {
		System.out.printf("O maior numero dos 3 numeros inseridos e %d", maxNum(90, 9, 200));
	}
}
