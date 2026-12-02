package Prova;

public class Votar {
	// Receber um número que representa a idade e dizer se a pessoa pode votar ou não.
	
	public static String podeVotar(int idade) {
		if (idade >= 16) {
			return String.format("O usuário pode votar, pois tem %d anos.", idade);
		} else {
			return String.format("O usuário NÃO pode votar, pois tem apenas %d anos.", idade);	
		}
	}
	
	public static void main(String[] args) {
		System.out.println(podeVotar(16));
	}
}
