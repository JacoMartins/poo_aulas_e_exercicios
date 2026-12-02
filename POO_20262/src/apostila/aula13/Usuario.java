package apostila.aula13;

public class Usuario implements Autenticavel {
	private String nome;
	private String senha;
	
	public Usuario(String nome, String senha) {
		this.nome = nome;
		this.senha = senha;
	}
	
	public boolean autenticar(String senha) {
		if(senha.equals(this.senha)) return true;
		return false;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public String getCredencial() {
		return this.senha;
	}
}
