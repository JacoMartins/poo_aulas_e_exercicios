package lista2.parte1;

public class Questão48 {
//	48. Operadores ternários podem ser aninhados? Dê um exemplo que classifica uma nota como 
//	"Excelente" (>= 9), "Bom" (>= 7) ou "Insuficiente" (< 7).
//	R => Sim, podem. Exemplos abaixo.
	
	public static String classificarNota(int nota) {
		return nota >= 9 ? "Excelente" : nota >= 7 ? "Bom" : "Insuficiente";
	}
	
	public static void main(String[] args) {
		System.out.println(classificarNota(9));
		System.out.println(classificarNota(7));
		System.out.println(classificarNota(6));
	}
}
