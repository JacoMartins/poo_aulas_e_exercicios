package apostila.aula13;

public class Dispositivo implements Autenticavel {
	private String nome;
	private String codigo;
	
	public Dispositivo(String nome, String codigo) {
		this.nome = nome;
		this.codigo = codigo;
	}
	
	public boolean autenticar(String codigo) {
		if (codigo.equals(this.codigo)) return true;
		return false;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public String getCredencial() {
		return this.codigo;
	}
}
