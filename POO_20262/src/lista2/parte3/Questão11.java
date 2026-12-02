package lista2.parte3;

public class Questão11 {
	// 3ª Parte: Programas Integrando os Conceitos

	// 11. Classificador de Triângulos (Enum + Função)
	// Crie um enum TipoTriangulo (EQUILATERO, ISOSCELES, ESCALENO). Escreva uma função que recebe três lados e retorna o tipo do triângulo 
	// usando o enum.
	
	enum TipoTriangulo {
		EQUILÁTERO,
		ISÓCELES,
		ESCALENO
	}
	
	public static TipoTriangulo obterTipo(int a, int b, int c) {
		if (a == b && a == c) return TipoTriangulo.EQUILÁTERO;
		else if (
			a == b && a != c ||
			a == c && a != b ||
			c == b && c != a
		) return TipoTriangulo.ISÓCELES;
		else return TipoTriangulo.ESCALENO;
	}
	
	public static void main(String[] args) {
		System.out.println(obterTipo(2, 3, 4));
	}
}
