package apostila.aula11;

public class Retangulo extends Forma {
	private double largura, altura;
	
	public Retangulo(double largura, double altura) {
		this.largura = largura;
		this.altura = altura;
	}
	
	@Override
	public double area() {
		return largura * altura;
	}
}
