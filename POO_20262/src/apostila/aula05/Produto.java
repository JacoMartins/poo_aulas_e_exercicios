package apostila.aula05;

public class Produto {
	private String nome;
	private double preço;
	
	Produto (String nome, double preço) {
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
	
	public double getPreço() {
		System.out.println(this.preço);
		return this.preço;
	}
	
	public static void main(String[] args) {
		Produto carro = new Produto("Chevete", 30000);
		carro.setPreço(25000.00);
		carro.getPreço();
	}
}
