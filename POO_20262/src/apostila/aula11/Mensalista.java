package apostila.aula11;

public class Mensalista extends Funcionario {
	private double salarioFixo;
	
	public Mensalista(double salarioFixo) {
		this.salarioFixo = salarioFixo;
	}
	
	@Override
	public double calcularSalario() {
		return this.salarioFixo;
	}
}
