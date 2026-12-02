package apostila.aula07;

public class Aluno {
	public static int alunoCounting;
	private int id;
	private String nome;
	private int nota;
	
	public Aluno (String nome) {
		this.id = alunoCounting;
		this.nome = nome;
		alunoCounting++;
	}
	
	public Aluno (String nome, int nota) {
		this.id = alunoCounting;
		this.nome = nome;
		if (nota > 10 || nota < 0) {
			System.out.println("Imposs�vel instanciar classe: A nota h� de estar no intervalo entre 0 e 10.");
		}
		
		this.nota = nota;
		alunoCounting++;
	}
	
	public int getNota() {
		System.out.println(this.nota);
		return this.nota;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNota(int nota) {
		if (nota > 10 || nota < 0) {
			System.out.println("Imposs�vel alterar nota: A nota h� de estar no intervalo entre 0 e 10.");
		}
		
		this.nota = nota;
	}
		
	public static void main(String[] args) {
		Aluno Jaco = new Aluno("Jaco", 10);
		Jaco.setNota(0);
		Jaco.getNota();
	}
}

