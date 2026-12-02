package lista2.parte1;

public class Questão34 {
//	34. Crie uma função recursiva que calcula a potência de um número (x^n).

	public static int pow(int num, int power) {
		if (power <= 1) return 1;
		return pow(num, power - 1) * num;
	}
	
	public static void main(String[] args) {
		System.out.println(pow(5, 2));
	}
}
