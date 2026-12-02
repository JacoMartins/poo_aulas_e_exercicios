package lista2.parte1;

public class Questão15 {
//	15. Escreva um código que some todos os elementos de um array de inteiros.

	public static void main(String[] args) {
		int[] array = {5, 10, 15,20};
		int soma = 0;
		
		for (int i = 0; i < array.length; i++) {
			soma += array[i];
		}
		
		System.out.println(soma);
	}
}
