package apostila.aula07;

public class Produto {
	private String nome;
	private double preço;
	
	public Produto (String nome, double preço) {
		this.nome = nome;
		this.preço = preço;
	}
	
	public void setPreço(double preço) {
		if (preço < 0) {
			System.out.printf("Não é possivel colocar um preço negativo. O preço continua %.2f" + "\n", this.preço);
			return;
		}
		
		this.preço = preço;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public double getPreço() {
		return this.preço;
	}
	
	public static void main(String[] args) {
		Produto carro = new Produto("Chevete", 30000);
		carro.setPreço(25000.00);
		carro.getPreço();
	}
}