package apostila.aula07;

import java.util.ArrayList;
import java.util.List;

public class Autor {
	private String nome;
	private List<Livro> livros = new ArrayList<Livro>(); 
	
	public Autor (String nome) {
		this.nome = nome;
	}
	
	public Autor (String nome, Livro livros[]) {
		this.nome = nome;
	}
	
	String getNome() {
		return this.nome;
	}
	
	void acrescentarLivro(Livro livro) {
		this.livros.add(livro);
	}
	
	void removerLivro(String titulo) {
		this.livros.removeIf(livro -> livro.getTitulo().equals(titulo));
	}
}
