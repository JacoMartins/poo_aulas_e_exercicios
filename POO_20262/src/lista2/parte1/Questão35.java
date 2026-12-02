package lista2.parte1;

public class Questão35 {
//	35. Implemente uma função recursiva que verifica se uma String é um palíndromo.

	public static boolean éPalíndromo(String string) {
		if (string.isEmpty() || string.length() == 1) return true;		
		
		String miolo = string.substring(1, string.length() - 1);
		String primeiro_char = string.substring(0, 1);
		String ultimo_char = string.substring(string.length() - 1, string.length());
		
		return (primeiro_char.equalsIgnoreCase(ultimo_char)) && éPalíndromo(miolo);
	}
	
	public static void main(String[] args) {
		System.out.println(éPalíndromo("assa"));
	}
}
