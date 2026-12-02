package lista2.parte2;

import java.util.Scanner;

public class Questão03 {
//	3. Par ou Ímpar
//	Peça um número ao usuário e determine se ele é par ou ímpar. Use o operador de módulo % para verificar o resto da divisão por 2.

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Insira um número: ");
		int num = scanner.nextInt();
		scanner.close();
		
		System.out.println(num % 2 == 0 ?  String.format("O número %d é par.", num) : String.format("O número %d é ímpar.", num));
	}
}
