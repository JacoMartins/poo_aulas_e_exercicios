package apostila.aula02;

public class Pessoa {
	String nome;
	int idade;
	
	static void aniversario(Pessoa p) {
		p.idade += 1;
	}
	
	public static void main(String[] args) {
		Pessoa p1 = new Pessoa();
		Pessoa p2 = p1;
		
		p1.nome = "Roberto";
		p1.idade = 16;
		
		System.out.println(p1.nome);

		p2.nome = "Jeremias";
		p2.idade = 20;
		
		System.out.println(p2.idade);
		
		aniversario(p2);
		
		System.out.println(p2.idade);
	}
}
