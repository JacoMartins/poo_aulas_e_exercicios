package apostila.aula13;

public class Fatura implements Pagavel {
	private double valor;
	
	public Fatura(double valor) { this.valor = valor; }
	
	@Override
	public double calcularPagamento() {
		 return valor;
	}
	
	public static void main(String[] args) {
		Pagavel[] aPagar = { new Funcionario(5000), new Fatura(1200) };
		
		double total = 0;
		
		for (Pagavel item : aPagar) {
			total += item.calcularPagamento(); // cada um responde à sua maneira
		}
		
		System.out.println(total); // 6200.0
	}
}