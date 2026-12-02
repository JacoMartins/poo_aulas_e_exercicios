package apostila.aula10;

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
		return super.salario * 0.20;
	}
	
	public static void main(String[] args) {
		Funcionario f = new Gerente("Roberio", 6000.0, 7239);
		Funcionario[] colaboradores = {
				new Gerente("Marcelo", 6000.0, 3319),
				new Vendedor("Marcos", 2000.0),
				new Funcionario("Jose", 2000.0),
				new Estagiario("Jonas", 750.0)
		};
		
		System.out.println(f.calcularBonus());
		System.out.println();
		
		for (Funcionario funcionario : colaboradores) {
			System.out.println(funcionario.calcularBonus());
			
			// instanceof is an operator
			if (funcionario instanceof Vendedor) {
				((Vendedor) funcionario).registrarVenda(5000.00);
			}
		}
		
		Funcionario.folhaTotal(colaboradores);
	}
}
