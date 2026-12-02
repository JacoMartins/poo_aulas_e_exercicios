package apostila.aula05;

public class ContaBancaria {
	String titular;
	private double saldo;
	
	ContaBancaria(String titular, double saldo) {
		if (titular.isBlank()) {
			System.out.println("Não é possível criar uma conta para uma pessoa sem nome. Nome ajustado para SemNome");
			titular = "SemNome";
		}
		
		if (saldo < 0) {
			saldo = 0;
			System.out.println("Saldo inicial inválido. Ajustado para zero.");
		}
		
		this.titular = titular;
		this.saldo = saldo;
	}
	
	void depositar(double valor) {
		this.saldo += valor;
	}
	
	boolean sacar(double valor) {
		if (valor > 0 && valor <= this.saldo) {
			this.saldo -= valor;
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
	
	boolean transferir(ContaBancaria destino, double valor) {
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
		ContaBancaria conta = new ContaBancaria("Claudio", 500);
		conta.getSaldo();
	}
}
