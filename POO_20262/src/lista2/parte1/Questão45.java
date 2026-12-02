package lista2.parte1;

public class Questão45 {
//	45. Reescreva o seguinte código usando operador ternário:
//
//	if (idade >= 18) {
//	    status = "Maior de idade";
//	} else {
//	    status = "Menor de idade";
//	}
//
	
	public static String éMaior(int idade) {
		return idade >= 18 ? "Maior de idade" : "Menor de idade";
	}
	
	public static void main(String[] args) {
		System.out.println(éMaior(14));
	}
}
