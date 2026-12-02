package lista2.parte2;

public class Questão09 {
//	9. Verificação de Maioridade
//	Peça duas idades e verifique se ambas as pessoas são maiores de idade (>= 18). 
//	Use operadores lógicos (&&) e relacionais para fazer a verificação.
	
	public static String ambosMaiores(int idade1, int idade2) {
		if (idade1 >= 18 && idade2 >= 18) {
			return String.format("Ambas pessoas são maiores de idade. Idades: %d, %d.", idade1, idade2);
		} else {
			return String.format("Uma ou ambas pessoas são menores de idade. Idades: %d, %d", idade1, idade2);
		}
	}
	
	public static void main(String[] args) {
		System.out.println(ambosMaiores(18, 21));
	}
}
