package apostila.aula04;

public class Retângulo {
	double largura;
	double altura;
	
	Retângulo (double largura, double altura) {
		this.largura = largura;
		this.altura = altura;
	}
	
	Retângulo (double lado) {
		this(lado, lado);
	}
	
	double area() {
		return largura * altura;
	}
	
	double perimetro() {
		return 2 * (largura + altura);
	}
	
	void redimensionar(double fator) {
		this.largura = largura * fator;
		this.altura = altura * fator;
	}
	
	public static void main(String[] args) {
		Retângulo r1 = new Retângulo(5, 10);

		Retângulo r2 = new Retângulo(2, 6);
		
		System.out.println(String.format("O retângulo R1 tem área de %.2f m2", (float) r1.largura / r1.altura));
		System.out.println(String.format("O retângulo R2 tem área de %.2f m2", (float) r2.largura / r2.altura));
	}
}