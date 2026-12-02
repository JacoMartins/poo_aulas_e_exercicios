package apostila.aula02;

public class Livro {
	String título;
	String autor;
	int anoPublicação;
	boolean disponível;
	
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
		Livro livroDoIago = new Livro();
		Livro livroDoThiago = new Livro();
		
		livroDoIago.autor = "Iago";
		livroDoIago.título = "A máfia dos mendigos";
		livroDoIago.anoPublicação = 2026;
		livroDoIago.disponível = true;
		
		livroDoThiago.autor = "Primo Rico";
		livroDoThiago.título = "Como ficar rico";
		livroDoThiago.anoPublicação = 2026;
		livroDoThiago.disponível = false;
		
		System.out.println(livroDoIago.título);
		System.out.println(livroDoIago.autor);
		System.out.println(livroDoIago.anoPublicação);
		System.out.println(livroDoIago.disponível);
		
		System.out.println(livroDoThiago.título);
		System.out.println(livroDoThiago.autor);
		System.out.println(livroDoThiago.anoPublicação);
		System.out.println(livroDoThiago.disponível);
		
		Livro ciencias = new Livro();

		ciencias.anoPublicação = 2020;
		ciencias.autor = "FTD";
		ciencias.disponível = true;
		ciencias.título = "Ciências da natureza 2020";
		
		Livro ciências = new Livro();
	
		ciências.anoPublicação = 2020;
		ciências.autor = "FTD";
		ciências.disponível = true;
		ciências.título = "Ciências da natureza 2020";
		
		System.out.printf("==: %b\n", ciências == ciencias);
		
		System.out.println(ciencias.emprestar());
		System.out.println(ciencias.emprestar());

		System.out.println(ciencias.devolver());
		System.out.println(ciencias.devolver());
	}
}
