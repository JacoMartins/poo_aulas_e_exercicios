package apostila.aula06;

public class Círculo {
	static final double PI = 3.14;
	
	double area(double raio) {
		return PI * (raio * raio);
	}
	
	public static void main(String args[]) {
		Círculo c1 = new Círculo();
		Círculo c2 = new Círculo();
		
		System.out.println(c1.area(1.41));
		System.out.println(c2.area(4));
	}
}
