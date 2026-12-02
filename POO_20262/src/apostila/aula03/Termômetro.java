package apostila.aula03;

public class Termômetro {
	float celsius;
	
	double paraFahrenheit() {
		return celsius * 1.8 + 32;
	}
	
	double paraKelvin() {
		return celsius + 273.15;
	}
	
	public static void main(String[] args) {
		Termômetro termometro = new Termômetro();
		termometro.celsius = 30;
		
		System.out.println(termometro.paraFahrenheit());
		System.out.println(termometro.paraKelvin());
	}
}
