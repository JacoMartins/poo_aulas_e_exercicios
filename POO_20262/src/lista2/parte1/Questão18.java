package lista2.parte1;

import java.util.Scanner;

public class Questão18 {
//  18. Escreva um código que peça o nome do usuário e imprima "Olá, [nome]!".

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Insira o seu nome: ");
		String nome = scanner.nextLine();
		
		scanner.close();
		
		System.out.printf("Olá, %s!\n", nome);
	}
}
