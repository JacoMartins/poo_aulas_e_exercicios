package apostila.aula03;

public class ContaBancária {
	String titular;
	double saldo;
	
	void depositar(double valor) {
		saldo = saldo + valor;
	}
	
	boolean sacar(double valor) {
		if (valor > 0 && valor <= saldo) {
			saldo = saldo - valor;
			return true;
		}
		
		return false;
	}
	
	double getSaldo() {
		return saldo;
	}
	
	void setTitular(String titular) {
		this.titular = titular;
	}
	
	boolean transferir(ContaBancária destino, double valor) {
		if (this.saldo >= valor) {
			this.sacar(valor);
			destino.depositar(valor);
			
			System.out.printf("A transferência no valor de R$ %.2f foi realizada com sucesso.\n", valor, this.saldo);
			return true;			
		} else {
			System.out.printf("Não foi possível realizar a transferência no valor de R$ %.2f pois não há saldo suficiente. (R$ %.2f)\n", valor, this.saldo);
			return false;
		}
	}
	
	public static void main(String[] args) {
		ContaBancária c1 = new ContaBancária();
		ContaBancária c2 = new ContaBancária();
		c1.depositar(200.0);
		
		c1.transferir(c2, 250);
		
//		if (c1.sacar(50.0)) {
//			System.out.printf("Saque ok. Saldo: %.2f\n", c1.getSaldo());
//		} else {
//			System.out.println("Saldo insuficiente.");
//		}
	}
}
