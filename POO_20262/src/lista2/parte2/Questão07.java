package lista2.parte2;

public class Questão07 {
//	7. Verificação de Votação
//	Peça a idade do usuário e verifique se ele pode votar (idade >= 16). 
//	Use operadores relacionais para determinar se a idade é suficiente para votar.
	
	public static String podeVotar(int idade) {
		if (idade >= 16) 
			return String.format("O usuário tem %d anos, portanto, pode votar.", idade);
		else
			return String.format("O usuário tem %d anos, portanto, NÃO pode votar.", idade);
	}
	
	public static void main(String[] args) {
		System.out.println(podeVotar(20));
	}
}
