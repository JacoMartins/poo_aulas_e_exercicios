package lista2.parte1;

import java.util.Scanner;

public class Questão09 {
//	9. Escreva uma estrutura `if-else` que verifique se um número é positivo, negativo ou zero.

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Informe um número: ");
		
		int num = scanner.nextInt();
		
		scanner.close();
		
		if (num > 0) System.out.printf("O número informado (%d) é positivo.", num);
		else if (num == 0) System.out.printf("O número informado (%d) é zero.", num);
		else System.out.printf("O número informado (%d) é negativo.", num);
	}
}
