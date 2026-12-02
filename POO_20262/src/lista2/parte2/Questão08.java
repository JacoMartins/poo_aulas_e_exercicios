package lista2.parte2;

public class Questão08 {
//	8. Operadores de Incremento
//	Declare uma variável contador com valor inicial de 5. Use o operador de incremento ++ 
//	para aumentar o valor e exiba o novo valor. Em seguida, use o operador de decremento -- 
//	para diminuir o valor e mostre o resultado.

	public static void main(String[] args) {
		int contador = 5;
		System.out.printf("Valor inicial: %d.\n", contador);
		
		contador++;
		System.out.printf("Valor após operador ++: %d.\n", contador);
		
		contador--;
		System.out.printf("Valor após operador --: %d.\n", contador);
	}
}
