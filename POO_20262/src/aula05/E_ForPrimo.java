package aula05;

public class E_ForPrimo {
	public static void main(String[] args) {
		int number = 4;
		boolean primo = true;
		
		if (number == 2 || number == 3) {
			primo = true;
		}
		else if (number == 1) primo = false;
		else {
			
			for (int i = 2; i < number; i++) {
				if (number % i == 0) {
					primo = false;
				}
			}
		}
		
		System.out.println(primo);
	}
}
