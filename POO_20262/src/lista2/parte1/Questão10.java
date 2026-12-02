package lista2.parte1;

public class Questão10 {
//	10. Use um `switch-case` para imprimir o dia da semana (1 = Domingo, 2 = Segunda, etc.).

	public static void main(String[] args) {
		int dia = 4;
		
		switch (dia) {
			case 1:
				System.out.println("Domingo");
				break;
			case 2:
				System.out.println("Segunda");
				break;
			case 3:
				System.out.println("Terça");
				break;
			case 4:
				System.out.println("Quarta");
				break;
			case 5:
				System.out.println("Quinta");
				break;
			case 6:
				System.out.println("Sexta");
				break;
			default: System.out.println("Sábado");
		}
	}
}
