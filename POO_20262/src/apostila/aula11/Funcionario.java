package apostila.aula11;

public abstract class Funcionario {
	public abstract double calcularSalario();
	
	public static double calcularFolha(Funcionario[] lista) {
		double totalFolha = 0.0;
		
		for (Funcionario f : lista) {
			totalFolha += f.calcularSalario();
		}
		
		return totalFolha;
	}
	
	public static void main(String[] args) {
		Funcionario[] funcionarios = {
			new Horista("40:23", 40.00),
			new Mensalista(4000.00),
			new Mensalista(1632.00),
			new Horista("20:07", 40.00),
			new Horista("22:34", 86.00)
		};
		
		System.out.println("Total Folha: " + Funcionario.calcularFolha(funcionarios));
	}
}
