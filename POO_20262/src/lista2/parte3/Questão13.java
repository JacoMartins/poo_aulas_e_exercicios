package lista2.parte3;

public class Questão13 {
//	13. Contador Recursivo de Dígitos
//	Escreva uma função recursiva que conta quantos dígitos um número possui (ex: 12345 tem 5 dígitos).

	public static int obterDigitos(int num) {
		if (num / 10 == 0) return 1;
		
		return 1 + obterDigitos(num / 10);
	}
	
	public static void main(String[] args) {
		System.out.println(obterDigitos(2026));
	}
}
