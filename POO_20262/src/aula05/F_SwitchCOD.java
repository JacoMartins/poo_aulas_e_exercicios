package aula05;

import java.util.Scanner;

public class F_SwitchCOD {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String fruta = scanner.nextLine();
		
		scanner.close();
		
		switch (fruta) {
		case "banana":
			System.out.println("6023");
			break;
		case "maca":
			System.out.println("6043");
			break;
		case "tomate":
			System.out.println("7123");
			break;

		default:
			break;
		}
	}
}
