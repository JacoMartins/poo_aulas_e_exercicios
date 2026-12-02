package apostila.aula04;

public class Círculo {
	double raio = 0;
	
	double área() {
		return Math.PI * (raio * raio);
	}
	
	Círculo(double raio) {
		this.raio = raio;
	}
	
	public static void main(String[] args) {
		Círculo circulo = new Círculo(3);
		
		System.out.printf("%.2f", circulo.área());
	}
}
