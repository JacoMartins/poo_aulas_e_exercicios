package apostila.aula03;

public class Calculadora {
	int somar(int a, int b) {
		System.out.println("Método 1");
		return a + b;
	}
	
	int somar(int a, int b, int c) {
		System.out.println("Método 2");
		return a + b + c;
	}
	
	double somar(double a, double b) {
		System.out.println("Método 3");
		return a + b;
	}
	
	public static void main(String[] args) {
		Calculadora calculadora = new Calculadora();
		
		calculadora.somar(1, 2);
		calculadora.somar(1, 2, 3);
		calculadora.somar(1, 2.5);
	}
}
