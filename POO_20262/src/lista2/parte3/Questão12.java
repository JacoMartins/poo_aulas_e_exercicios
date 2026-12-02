package lista2.parte3;

public class Questão12 {
//	12. Sistema de Notas (Operador Ternário + Função)
//	Crie uma função que recebe uma nota e retorna o conceito: "A" (>= 9), "B" (>= 7), "C" (>= 5) ou "D" (< 5). Use operadores ternários aninhados.

	public static char calcularNota(int nota) {
		return nota >= 9 ? 'A' : nota >= 7 ? 'B' : nota >= 5 ? 'C' : 'D';
	}
	
	public static void main(String[] args) {
		System.out.println(calcularNota(9));
	}
}
