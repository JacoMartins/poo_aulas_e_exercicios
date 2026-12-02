package apostila.aula02;

public class Retangulo {
	double largura;
	double altura;
	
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
		Retangulo r1 = new Retangulo();
		r1.largura = 5;
		r1.altura = 10;
		
		Retangulo r2 = new Retangulo();
		r2.largura = 8;
		r2.altura = 5;
		
		System.out.println(String.format("O retângulo R1 tem área de %.2f m2", (float) r1.largura / r1.altura));
		System.out.println(String.format("O retângulo R2 tem área de %.2f m2", (float) r2.largura / r2.altura));
	}
}
