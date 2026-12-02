package lista2.parte1;

public class Questão26 {
//	26. Crie uma função converterCelsiusParaFahrenheit que recebe uma temperatura em Celsius e retorna
//	o valor em Fahrenheit.
	
	public static float converterCelsiusParaFahrenheit(int t) {
		return t * (9f/5) + 32; 
	}
	
	public static void main(String[] args) {
		System.out.println(converterCelsiusParaFahrenheit(32));
	}
}
