package apostila.aula04;

public class Pessoa {
	String nome;
	int idade;
	
	Pessoa (String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
	
	Pessoa (String nome) {
		this(nome, 0);
	}
	
	static void aniversario(Pessoa p) {
		p.idade += 1;
	}
	
	public static void main(String[] args) {
		
	}
}
