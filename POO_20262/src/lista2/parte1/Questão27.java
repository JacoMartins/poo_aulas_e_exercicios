package lista2.parte1;

public class Questão27 {
//	27. Escreva uma função contarVogais que recebe uma String e retorna quantas vogais ela contém.
	
	public static int contarVogais(String texto) {
		int contagem = 0;
		String vogais = "aáãàeéèêiíoóòõuú";
		
		for (int i = 0; i < texto.length(); i++) {
			char c = Character.toLowerCase(texto.charAt(i));
			if (vogais.indexOf(c) != -1) contagem++;
		}
		
		return contagem;
	}
	
	public static void main(String[] args) {
		System.out.println(contarVogais("Babado"));
	}
}
