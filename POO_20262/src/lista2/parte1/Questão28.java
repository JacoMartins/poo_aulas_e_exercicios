package lista2.parte1;

public class Questão28 {
//	28. Escreva uma função recursiva que calcula o fatorial de um número.
	
	public static int fatorial(int num) {
		if (num == 1) return 1;
		return num * fatorial(num - 1);
	}
	
	public static void main(String[] args) {
		System.out.println(fatorial(5));
	}
}
