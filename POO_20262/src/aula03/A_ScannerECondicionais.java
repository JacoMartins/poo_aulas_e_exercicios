package aula03;

import java.util.Scanner;

public class A_ScannerECondicionais {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Insira um número: ");
		Integer number = scanner.nextInt();
		
		scanner.close();
		
		String analysis = number % 2 == 0 ? "par" : "impar";
	
		System.out.printf("O numero %d é %s.", number, analysis);
	}
}
