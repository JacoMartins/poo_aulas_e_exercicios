package apostila.aula08;

public class Gerente extends Funcionario{
	private int senha;
	
	public Gerente(String nome, double salario, int senha) {
		super(nome, salario);
		this.senha = senha;
	}
	
	public void demitirVendedor(Vendedor vendedor) {
		System.out.printf("%s, você está demitido!\n", vendedor.getNome());
	}
	
	public static void main(String[] args) {
		Gerente gerente = new Gerente("Jose", 50000, 1234);
		Vendedor vendedor = new Vendedor("Judas", 5000);
		
		gerente.exibir();
		gerente.demitirVendedor(vendedor);
		
		vendedor.exibir();
		vendedor.registrarVenda(40.00);
	}
}
