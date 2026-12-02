package apostila.aula13;

public class Funcionario implements Pagavel {
	private double salario;
	
	public Funcionario(double salario) {
		 this.salario = salario;
	}
	
	@Override
	public double calcularPagamento() { // cumpre o contrato
		 return salario;
	}
	
	public static void main(String[] args) {
		double totalPagamentos = 0.0;
		
		Pagavel[] pagamentosPendentes = {
			new Funcionario(5000),
			new Fatura(120),
			new Fatura(200),
			new Funcionario(1632)
		};
		
		for (Pagavel pagamentoPendente : pagamentosPendentes) {
			totalPagamentos += pagamentoPendente.calcularPagamento();
		}
		
		System.out.println(totalPagamentos);
	}
}