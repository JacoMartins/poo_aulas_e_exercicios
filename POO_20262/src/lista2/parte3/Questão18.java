package lista2.parte3;

public class Questão18 {
//	18. Verificador de Palíndromo (Recursiva + Ternário)
//	Crie uma função recursiva que verifica se uma palavra é palíndromo. Use operador ternário para retornar o resultado booleano de forma concisa.

	public static String éPalíndromo(String palavra) {
		if (palavra.length() == 0 || palavra.length() == 1) return "Palíndromo";
		
		String miolo = palavra.substring(1, palavra.length() - 1);
		String primeira = palavra.substring(0, 1);
		String ultima = palavra.substring(palavra.length() - 1, palavra.length());
		
		if (!primeira.equalsIgnoreCase(ultima))
			return "Não palíndromo";
		
		return éPalíndromo(miolo);
	}
	
	public static void main(String[] args) {
		System.out.println(éPalíndromo("Agarra"));
	}
}
