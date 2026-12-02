package aula04;

import java.util.Scanner;

public class B_WhileFatorial {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Insira um numero a ser fatorializado:");
		int entrada = scanner.nextInt();
		int i = entrada;
		int j = i;
		
		while (i > 1) {
			System.out.println(j);
			i--;
			j = j * i;
		}
		
		scanner.close();
	}
}
