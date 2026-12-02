package apostila.aula06;

// F = C - 32 * 9

public class ConversorTemperatura {
	static float CelsiusParaFahrenheit(float celsius) {
		return celsius * (9f/5f) + 32;
	}
	
	static float CelsiusParaKelvin(float celsius) {
		return celsius + 273.15f;
	}
	
	public static void main(String args[]) {
		System.out.println(ConversorTemperatura.CelsiusParaFahrenheit(30.00f));
		System.out.println(ConversorTemperatura.CelsiusParaKelvin(30.00f));
	}
}
