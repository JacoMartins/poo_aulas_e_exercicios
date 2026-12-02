package apostila.aula06;

public class Pedido {
	int id;
	
	Pedido () {
		this.id = GeradorDeId.próximo();
	}
	
	public static void main(String[] args) {
		Pedido[] pedidos = new Pedido[3];
		
		for (Pedido pedido: pedidos) {
			pedido = new Pedido();
			System.out.println(pedido.id);
		}
	}
}
