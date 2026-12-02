package aula06;

public class Calculadora {
	public static int sum(int a, int b) {
		return a + b;
	}
	
	public static int subtract(int a, int b) {
		return a - b;
	}
	
	public static String imc(float peso, float altura) {
		float imc = peso / (altura * altura);
		
		if (imc < 18.5) return "abaixo do peso";
		else if (imc >= 18.5 && imc < 25) return "no peso ideal";
		else if (imc >= 25 && imc < 30) return "acima do peso";
		else if (imc >= 30 && imc < 35) return "em obesidade";
		else return "em obesidade extrema";
	}
	
	public static int fatorial(int n) {
		if (n == 1) return 1;
		return n * fatorial(n - 1);
	}
	
	public static int somatorio(int n) {
		if (n == 1) return 1;
		return n + somatorio(n - 1);
	}
	
	public static long fib(int n) {
		if (n <= 1) return n;
		return fib(n - 1) + fib(n - 2);
	}
	
	public static void main(String[] args) {
		int resultado = sum(5, 3);
		int resultadoSub = subtract(2, 3);
		String resultadoIMC = imc(74.5f, 1.76f);
		int resultadoFat = fatorial(5);
		int resultadoSom = somatorio(100);
		long resultadoFib = fib(3);
		
		System.out.printf("Resultado da soma: %d.\n", resultado);
		System.out.printf("Resultado da subtracao: %d.\n", resultadoSub);
		System.out.printf("O resultado do IMC do usuario indica que ele esta %s.\n", resultadoIMC);
		System.out.printf("Resultado do fatorial de 5: %d.\n", resultadoFat);
		System.out.printf("Resultado do somatorio de 100: %d.\n", resultadoSom);
		System.out.printf("Resultado do Fibonacci de 50: %d.\n", resultadoFib);
	}
}
