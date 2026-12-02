package apostila.aula11;

public abstract class Forma {
	public abstract double area(); // sem corpo: cada forma calcula a sua
	
	public void descrever() { // método concreto, herdado normalmente
		System.out.println("Área: " + area());
	}
	
	public static void main(String[] args) {
//		Forma forma = new Forma(); *Cannot instantiate type Forma*
		
		Circulo c = new Circulo(2.0);
		c.descrever();
		
		Forma[] f = {
			new Circulo(1),
			new Circulo(4.5),
			new Retangulo(9, 3),
			new Circulo(7),
			new Retangulo(2,2),
			new Retangulo(1, 720)
		};
		
		for (Forma forma : f) {
			forma.descrever();
		}
	}
}
