package apostila.aula11;

public class PagamentoPIX extends Pagamento {
	public PagamentoPIX(double valor) {
		super(valor);
	}
	
	@Override
	public void processar() {
		System.out.println("Processando Pix de R$ " + valor);
	}
}
