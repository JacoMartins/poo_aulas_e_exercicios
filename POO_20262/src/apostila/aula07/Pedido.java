package apostila.aula07;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
	private static int pedidoCount;
	private int id;
	private Cliente cliente;
	
	private List<ItemPedido> items = new ArrayList<ItemPedido>();
	
	public Pedido(Cliente cliente) {
		this.id = pedidoCount;
		this.cliente = cliente;
		pedidoCount++;
	}
	
	public void adicionarItemPedido(ItemPedido item) {
		this.items.add(item);
	}
	
	public ItemPedido getItemPedido(int id) {
		return items.stream()
				.filter(item -> item.getId() == id)
				.findFirst()
				.orElse(null);
	}
	
	public List<ItemPedido> getItensPedidos() {
		return this.items;
	}
	
	public void imprimirItensPedidos() {
		this.items.forEach(item -> {
			System.out.printf("Id: %d\nProduto: %s\nPreço do produto: %.2f\nQuantidade: %d\nSubTotal: %.2f\n\n", item.getId(), item.getProduto().getNome(), item.getPreço(), item.getQuantidade(), item.subTotal());
		});
	}
	
	public void resumo() {		
		double total = this.items.stream()
				.mapToDouble(item -> item.subTotal())
				.sum();
		
		System.out.printf("Cliente: %s\n\nPedido:\n\n", cliente.getNome());
		
		this.items.forEach(item -> {
			System.out.printf("Id: %d\nProduto: %s\nPreço do produto: %.2f\nQuantidade: %d\nSubTotal: %.2f\n----\n\n", item.getId(), item.getProduto().getNome(), item.getPreço(), item.getQuantidade(), item.subTotal());
		});
		
		System.out.println();
		System.out.printf("Total: %.2f\n", total);
	}
	
	public static void main(String[] args) {
		Cliente cliente = new Cliente("José Carlos");
		Produto prod1 = new Produto("Corsa", 30000);
		Produto prod2 = new Produto("Casa do Flavio", 6000000);
		Produto prod3 = new Produto("TV", 2000);

		Pedido pedido1 = new Pedido(cliente);
		
		ItemPedido itemCarrinho1 = new ItemPedido(prod1, 2);
		ItemPedido itemCarrinho2 = new ItemPedido(prod2, 1);
		ItemPedido itemCarrinho3 = new ItemPedido(prod3, 5);
		
		itemCarrinho1.setQuantidade(3);
		
		pedido1.adicionarItemPedido(itemCarrinho1);
		pedido1.adicionarItemPedido(itemCarrinho2);
		pedido1.adicionarItemPedido(itemCarrinho3);
		
		pedido1.resumo();
	}
}
