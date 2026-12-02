package apostila.aula10;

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
	
	public static double folhaTotal(Funcionario[] equipe) {
		double total = 0.0;
		
		for (Funcionario f : equipe) {
			total += f.getSalario() + f.calcularBonus();
		}
		
		System.out.println("Folha Total: R$ " + total);
		
		return total;
	}
}
