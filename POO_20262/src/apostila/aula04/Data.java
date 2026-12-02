package apostila.aula04;

public class Data {
	int dia, mes, ano;
	
	Data(int dia, int mes, int ano) {
		if (dia < 1) {
			System.out.println("Não é possível um dia ser menor que 1. Ajustando para 1...");
			dia = 1;
		}
		
		if (mes < 1) {
			System.out.println("Não é possível um mês ser menor que 1. Ajustando para 1...");
			mes = 1;
		}
		
		switch (mes){
			case 1, 3, 5, 7, 8, 10, 12: {
				if (dia > 31) {
					System.out.printf("Para o mês %d, não é possível um dia ser maior que 31. Ajustando para 1...\n", mes);
					dia = 1;
				}
			} 
			break;
			case 2: {
				if (ano % 4 == 0) {
					System.out.printf("Para o mês 2 em ano bissexto, não é possível um dia ser maior que 29. Ajustando para 1...\n");
					dia = 1;
				} else {
					System.out.printf("Para o mês 2 em ano comum, não é possível um dia ser maior que 28. Ajustando para 1...\n");
					dia = 1;
				}
			}
			break;
			default: {
				if (dia > 30) {
					System.out.println("Para este mês, não é possível um dia ser maior que 30. Ajustando para 1...");
					dia = 1;
				}
			}
		}
		
		this.dia = dia;
		this.mes = mes;
		this.ano = ano;
	}
	
	public static void main(String[] args) {
		Data data = new Data(32, 2, 2023);
		
		System.out.printf("%d/%d/%d", data.dia, data.mes, data.ano);
	}
}
