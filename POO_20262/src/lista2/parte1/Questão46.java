package lista2.parte1;

public class Questão46 {
//	46. Use o operador ternário para determinar o maior entre dois números.

	public static int maior(int a, int b) {
		return a > b ? a : b;
	}
	
	public static void main(String[] args) {
		System.out.println(maior(95, 30));
	}
}
