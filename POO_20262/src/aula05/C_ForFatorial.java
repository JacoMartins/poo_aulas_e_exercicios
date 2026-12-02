package aula05;

import java.util.Scanner;

public class C_ForFatorial {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Insira um numero para ser fatorializado: ");
		
		int k = 1;
		
		for (int i = scanner.nextInt(); i > 0; i--) {			
			if (k > 1) System.out.println(k);
			k = k * i;
		}
		
		scanner.close();
	}
}
