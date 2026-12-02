package aula05;

public class E_ForPrimoRev {
	public static int[] generate_natural_array(int items) {
		int[] numbers = new int[items];

		for (int i = 0; i < numbers.length; i++)
			numbers[i] = i + 1;

		return numbers;
	}

	public static boolean is_prime(int number) {
		if (number == 1) return false;
		
		for (int i = 2; i < number; i++) {
			if (number % i == 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		int[] num_array = generate_natural_array(1000000);

		for (int n : num_array) {
			System.out.printf("O número %d %s.\n\n", n, is_prime(n) ? "é primo" : "não é primo");
		}
	}
}
