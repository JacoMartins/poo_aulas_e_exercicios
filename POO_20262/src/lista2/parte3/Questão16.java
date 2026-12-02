package lista2.parte3;

public class Questão16 {
//  16. Calculadora de Fibonacci (Recursiva vs Iterativa)
//	Implemente duas versões para calcular Fibonacci: uma recursiva e outra iterativa. Compare qual é mais eficiente para valores grandes.
	
	public static int fibRecur(int n) {
		if (n == 0) return 0;
	    if (n == 1) return 1;
		return fibRecur(n - 1) + fibRecur(n - 2);
	}
	
	public static int fibIter(int n) {
		int i = 0;
		int j = 1;
		
		for (int k = 0; k < n; k++) {
			int t = i + j;
			i = j;
			j = t;
		}
		
		return i;
	}
	
	public static long medirTempo(Runnable funcao) {
	    long inicio = System.nanoTime();
	    funcao.run();
	    long fim = System.nanoTime();
	    
	    long duracaoNanos = fim - inicio;
	    System.out.printf("Tempo de execução: %.6f segundos (%d ns)%n", 
	            duracaoNanos / 1_000_000_000.0, duracaoNanos);
	    
	    return duracaoNanos;
	}
	
	public static void main(String[] args) {
		System.out.println("Função Recursiva Fibonacci de 12...");
		medirTempo(() -> System.out.println(fibRecur(12)));
		
		System.out.println("Função Iterativa Fibonacci de 12...");
		medirTempo(() -> System.out.println(fibIter(12)));
	}
}
