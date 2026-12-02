package apostila.aula07;

public class ItemPedido {
	private static int itemPedidoCount;
	private int id;
	private Produto produto;
	private double preço;
	private int quantidade;
	
	public ItemPedido (Produto produto, int quantidade) {
		this.id = itemPedidoCount;
		this.produto = produto;
		this.quantidade = quantidade;
		this.preço = this.produto.getPreço();
		
		itemPedidoCount++;
	}
	
	public double subTotal() {
		return this.produto.getPreço() * quantidade;
	}	
	
	public double getPreço() {
		return this.preço;
	}
	
	public int getQuantidade() {
		return quantidade;
	}
	
	public boolean setQuantidade(int quantidade) {
		if (quantidade >= 0) {
			this.quantidade = quantidade;
			return true;
		}
		
		System.out.println("[ERRO] Impossível ter quantidade negativa de items.");
		
		return false;
	}
	
	public Produto getProduto() {
		return this.produto;
	}
	
	public int getId() {
		return this.id;
	}
	
	public static void main(String[] args) {
		Produto p1 = new Produto("Corsa", 30000);
		ItemPedido itemCarrinho = new ItemPedido(p1, 2);
		
		itemCarrinho.setQuantidade(3);
		System.out.println(itemCarrinho.getPreço());
	}
}
