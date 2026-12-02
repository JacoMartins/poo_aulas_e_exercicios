package apostila.aula04;

public class Livro {
	String título;
	String autor;
	int anoPublicação;
	boolean disponível;
	
	Livro (String título, String autor, int anoPublicação) {
		this.disponível = true;
		
		this.título = título;
		this.autor = autor;
		this.anoPublicação = anoPublicação;
	}
	
	boolean emprestar() {
		if (disponível == true)
		{
			System.out.println("O livro foi emprestado.");
			disponível = false;
			return false;
		}
		
		System.out.println("O livro já foi emprestado.");
		
		return false;
	}
	
	boolean devolver() {
		if (disponível == false)
		{
			System.out.println("O livro foi devolvido.");
			disponível = true;
			return true;
		}
		
		System.out.println("O livro já está disponível.");
		
		return true;
	}
	
	public static void main(String args[]) {
		Livro opequenoprincipe = new Livro("O pequeno príncipe", "Danielle", 1995);
	}
}
