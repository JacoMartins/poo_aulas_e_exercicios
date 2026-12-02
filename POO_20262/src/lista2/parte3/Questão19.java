package lista2.parte3;

public class Questão19 {
//	19. Conversor de Temperatura (Enum + Função)
//	Crie um enum Escala (CELSIUS, FAHRENHEIT, KELVIN). Implemente funções de conversão entre as escalas e use o enum para identificar a escala de origem e destino.
	
	public enum Escala {
		CELSIUS,
		FAHRENHEIT,
		KELVIN
	}
	
	public static float converter(float temperatura, Escala escalaOrigem, Escala escalaDestino) {
		switch (escalaOrigem) {
			case CELSIUS: 
				switch (escalaDestino) {
					case FAHRENHEIT: return temperatura * (9f/5) + 32; 
					case KELVIN: return temperatura + 273.15f; 
					default: return temperatura;
				}
			
			case FAHRENHEIT:
				switch (escalaDestino) {
					case CELSIUS: return (temperatura - 32) * (5f/9); 
					case KELVIN: return (temperatura - 32) * (5f/9) + 273.15f; 
					default: return temperatura;
				}
			
			default:
				switch (escalaDestino) {
					case CELSIUS: return temperatura - 273.15f;
					case FAHRENHEIT: return (temperatura - 273.15f) * (9f/5) + 32; 
					default: return temperatura;
				}
		}
	}
	
	public static void main(String[] args) {
		System.out.println(converter(30, Escala.KELVIN, Escala.CELSIUS));
	}
}
