package apostila.aula08;

public class Carro extends Veiculo {
	private int portas;
	
	public Carro(String marca, int ano, int portas) {
		super(marca, ano);
		this.portas = portas;
	}
}
