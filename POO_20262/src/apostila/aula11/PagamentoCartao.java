package apostila.aula11;

public class PagamentoCartao extends Pagamento {
	int parcelas = 1;
	
	public PagamentoCartao(double valor, int parcelas) {
		super(valor);
		this.parcelas = parcelas;
	}
	
	@Override
	public void processar() {
		System.out.printf(
			"Processando Pagamento Cartão de R$ %.2f em %dx de %.2f sem juros.\n",
			super.valor,
			this.parcelas,
			super.valor / this.parcelas
		);
	}
}
