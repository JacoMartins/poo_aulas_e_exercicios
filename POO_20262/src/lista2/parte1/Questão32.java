package lista2.parte1;

public class Questão32 {
//	32. Escreva uma função recursiva que inverte uma String.
	
	public static String inverterString(String string) {
		if (string.isEmpty()) return "";
		return inverterString(string.substring(1)) + string.substring(0, 1);
	}
	
	public static void main(String[] args) {
		System.out.println(inverterString("Anagrama"));
	}
}
