package lista2.parte1;

public class Questão51 {
//	51. Escreva uma expressão ternária que retorna o valor absoluto de um número (sem usar Math.abs()).

	public static int absoluto(int num) {
		return num >= 0 ? num : num * -1;
	}
	
	public static void main(String[] args) {
		System.out.println(absoluto(-5));
	}
}
