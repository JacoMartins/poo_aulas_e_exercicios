package apostila.aula07;

public class Livro {
	private String titulo;
	public Autor autor;
	
	public Livro (String titulo, Autor autor) {
		this.titulo = titulo;
		this.autor = autor;
	}
	
	String getAutorNome() {
		return this.autor.getNome();
	}
	
	String getTitulo() {
		return this.titulo;
	}
	
	public static void main(String args[]) {
		Autor autor1 = new Autor("Carlos Andrade");
		Livro VidaEGuerra = new Livro(
			"Vida e Guerra",
			autor1
		);
		
		System.out.println(VidaEGuerra.getAutorNome());
	}
}
