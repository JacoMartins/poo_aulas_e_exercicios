package aula04;

public class A_WhileNumerosPares {
	public static void main(String[] args) {
		int number = 0;
		
		while (number <= 20) {
			if (number % 2 == 0)
				System.out.println(number);
			
			number++;
		}
	}
}
