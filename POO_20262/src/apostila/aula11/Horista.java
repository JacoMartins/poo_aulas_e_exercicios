package apostila.aula11;

public class Horista extends Funcionario {
	private String horasTrabalhadas;
	private double valor;
	
	public Horista(String horasTrabalhadas, double valor) {
		this.horasTrabalhadas = horasTrabalhadas;
		this.valor = valor;
	}
	
	public double converterHoraParaDouble(String horas) {
		String[] p = horas.split(":");
	    return Integer.parseInt(p[0]) + Integer.parseInt(p[1]) / 60.0;
	}
	
	@Override
	public double calcularSalario() {
		double horas = converterHoraParaDouble(this.horasTrabalhadas);
		return this.valor * horas;
	}
}
