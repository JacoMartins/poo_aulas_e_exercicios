package apostila.aula09;

public class Gerente extends Funcionario{
	private int senha;
	
	public Gerente(String nome, double salario, int senha) {
		super(nome, salario);
		this.senha = senha;
	}
	
	public void demitirVendedor(Vendedor vendedor) {
		System.out.printf("%s, você está demitido!\n", vendedor.getNome());
	}
	
	@Override
	public double calcularBonus() {
		return super.calcularBonus() * 0.20;
	}
}
