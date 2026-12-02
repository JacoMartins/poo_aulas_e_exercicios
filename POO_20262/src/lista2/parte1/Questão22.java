package lista2.parte1;

import java.util.Scanner;

public class Questão22 {
//	22. Crie uma função ehPrimo que recebe um número e retorna true se ele for primo, false caso contrário.

	public static boolean éPrimo(int num) {
		if (num == 1) return false;
		else if (num == 2 || num == 3) return true;
		else {
			for (int i = 2; i < num; i++) {
				if (num % i == 0) return false; 
			}
		}
		
		return true;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Insira um número: ");
		int num = scanner.nextInt();
		scanner.close();
		
		System.out.printf("O número é %d é primo: %b", num, éPrimo(num));
	}
}
