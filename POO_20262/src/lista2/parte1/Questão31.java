package lista2.parte1;

public class Questão31 {
//	31. Implemente uma função recursiva que calcula a soma dos números de 1 até n.

	public static int somatorio(int num) {
		if (num <= 1) return num;
		
		return somatorio(num - 1) + num;
	}
	
	public static void main(String[] args) {
		System.out.println(somatorio(4));
	}
}
