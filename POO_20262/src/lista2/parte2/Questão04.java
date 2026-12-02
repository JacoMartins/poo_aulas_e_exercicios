package lista2.parte2;

public class Questão04 {
//	4. Comparação de Idade
//	Receba duas idades e determine qual é maior, ou se são iguais. Use operadores relacionais
//	(>, <, ==) para comparar as idades.

	public static String compararIdades(int idade1, int idade2) {
		if (idade1 > idade2) return String.format("A maior idade é %d anos.", idade1);
		else if (idade2 > idade1) return String.format("A maior idade é %d anos.", idade2);
		else return String.format("As duas idades são iguais: %d anos e %d anos.", idade1, idade2);
	}
	
	public static void main(String[] args) {
		System.out.println(compararIdades(30,30));
	}
}
