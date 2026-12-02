package apostila.aula11;

public abstract class Pagamento {
	protected double valor;
	
	public Pagamento(double valor) {
		this.valor = valor;
	}
	
	public abstract void processar(); // cada meio implementa
	
	public void registrarLog() { // comum a todos
		System.out.println("Pagamento de R$ " + valor + " registrado.");
	}
}
