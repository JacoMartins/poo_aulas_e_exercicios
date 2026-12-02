package lista2.parte1;

public class Questão29 {
//	29. Crie uma função recursiva para calcular o n-ésimo número da sequência de Fibonacci.

	public static int fib(int num) {
		if (num == 1) return 1;
		if (num < 1) return 0;
		
		return fib(num - 1) + fib(num - 2);
	}
	
	public static void main(String[] args) {
		System.out.println(fib(5));
	}
}
