package apostila.aula07;

public class Cliente {
	public static int clientCount;
	private int id;
	private String nome;
	
	public Cliente(String nome) {
		this.id = clientCount;
		this.nome = nome;
		clientCount++;
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNome(String nome) {
		if (nome.isBlank()) return;
		
		this.nome = nome;
	}
}
