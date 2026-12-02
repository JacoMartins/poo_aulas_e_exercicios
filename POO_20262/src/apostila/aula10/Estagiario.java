package apostila.aula10;

public class Estagiario extends Funcionario {
	public Estagiario(String nome, double salario) {
		super(nome, salario);
	}
	
	@Override
	public double calcularBonus() {
		return 0.0;
	}
}
