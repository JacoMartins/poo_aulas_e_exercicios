package apostila.aula05;

public class Livro {
	private String título;
	private String autor;
	private int anoPublicação;
	private boolean disponível;
	
	Livro (String título, String autor, int anoPublicação) {
		this.disponível = true;
		
		this.título = título;
		this.autor = autor;
		this.anoPublicação = anoPublicação;
	}
	
	String getTítulo() {
		return this.título;
	}
	
	String getAutor() {
		return this.autor;
	}
	
	int getAnoPublicação() {
		return this.anoPublicação;
	}
	
	void setTítulo(String título) {
		this.título = título;
	}
	
	void setAutor(String autor) {
		this.autor = autor;
	}
	
	void setAnoPublicação(int anoPublicação) {
		this.anoPublicação = anoPublicação;
	}
	
	boolean emprestar() {
		if (this.disponível == true)
		{
			System.out.println("O livro foi emprestado.");
			this.disponível = false;
			return true;
		}
		
		System.out.println("O livro já foi emprestado.");
		
		return false;
	}
	
	boolean devolver() {
		if (this.disponível == false)
		{
			System.out.println("O livro foi devolvido.");
			this.disponível = true;
			return true;
		}
		
		System.out.println("O livro já foi devolvido.");
		
		return false;
	}
	
	public static void main(String args[]) {
		Livro opequenoprincipe = new Livro("O pequeno príncipe", "Danielle", 1995);
	}
}
