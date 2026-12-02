package apostila.aula05;

public class Cidadao {
	private String cpf;
	
	Cidadao (String cpf) {
		this.cpf = cpf;
	}
	
	public String getCPF() {
		return this.cpf;
	}
}

/*
 * Um atributo somente leitura � prefer�vel quando ele � um atributo �nico,
 * usado para reconhecer o objeto ou imut�vel.
 * 
 * */