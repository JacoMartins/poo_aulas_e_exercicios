package lista2.parte2;

import java.util.Scanner;

public class Questão06 {
//	6. Desconto Aplicado
//	Crie um programa que calcula o preço com desconto. Receba o preço original e o percentual de 
//	desconto (ex: 15%). Use o operador de multiplicação * e subtração - para calcular o 
//	valor final.

	public static double preçoComDesconto(double preço, int porcentagem) {
		if (porcentagem > 100 || porcentagem < 0) {
			System.out.println("Desconto não pode ser maior que 100% ou menor que 0%.");
			return 0.0;
		}
		
		double desconto = preço * ((double) porcentagem / 100);
		preço -= desconto;
		
		return preço;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Insira o preço original: ");
		double preço_original = scanner.nextDouble();
		
		System.out.print("Insira a porcentagem do desconto: ");
		int desconto = scanner.nextInt();
		
		scanner.close();
		
		System.out.printf("Preço final: R$ %.2f.", preçoComDesconto(preço_original, desconto));
	}
}
