package apostila.aula10;

public class Vendedor extends Funcionario {
	private double totalVendas;
	
	public Vendedor(String nome, double salario) {
		super(nome, salario);
	}
	
	public void registrarVenda(double valor) {
		totalVendas += valor;
		
		System.out.println(this.totalVendas);
	}
}
