package apostila.aula13;

public class Produto implements Descontavel {
	private String nome;
	private double preco;
	
	public Produto(String nome, double preco) {
		this.nome = nome;
		this.preco = preco;
	}
	
	public double precoComDesconto() {
		return this.preco - this.preco * 0.2;
	}
	
	public String getNome() {
		return this.nome;
	}
}
