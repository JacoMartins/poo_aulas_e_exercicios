package ap1;

public class Questao1 {
	// 1) Reescreva o seguinte codigo usando operador ternario (4 esc.)
	
	public static void main(String[] args) {
		int idade = 17;
		
		String status = idade >= 18 ? "Maior de idade" : "Menor de idade";
		
		System.out.printf("Pessoa de %d anos: %s.", idade, status);
		System.out.println();
	}
}
