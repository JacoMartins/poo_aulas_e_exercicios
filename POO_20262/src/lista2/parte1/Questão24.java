package lista2.parte1;

public class Questão24 {
//	24. Escreva uma função que recebe três números e retorna o maior deles.
	
	public static int maiorDe(int i, int j, int k) {
		int maior = 0;
		
		if (i > j && i > k) maior = i;
		if (j > i && j > k) maior = j;
		if (k > j && k > i) maior = k;
		
		return maior;
	}
	
	public static void main(String[] args) {
		System.out.println(maiorDe(10, 5, 8));
	}
}
