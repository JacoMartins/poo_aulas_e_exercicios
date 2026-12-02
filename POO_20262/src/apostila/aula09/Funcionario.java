package apostila.aula09;

public class Funcionario {
	protected String nome;
	protected double salario;
	
	public Funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public double getSalario() {
		return this.salario;
	}
	
	public void exibir() {
		System.out.println(nome + " - R$ " + salario);
	}
	
	public double calcularBonus() {
		return salario * 0.10;
	}
	
	public final double calcularINSS() {
		return salario * 0.11;
	}
}
