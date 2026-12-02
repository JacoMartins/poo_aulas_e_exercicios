package lista2.parte1;

public class Questão04 {
//	4. Escreva um código que converta um `double` para `int` (com casting).
	
	public static int doubleParaInt(double num) {
		return (int) num;
	}
	
	public static void main(String[] args) {
		System.out.println(doubleParaInt(9.34));
	}
}
