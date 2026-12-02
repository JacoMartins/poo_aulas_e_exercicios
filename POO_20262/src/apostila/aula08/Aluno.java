package apostila.aula08;

// LandBoarding detector de sinais
public class Aluno extends Pessoa {
	private int matricula;
	
	public Aluno (String nome, int idade, int matricula) {
		super(nome, idade);
		this.matricula = matricula;
	}
	
	public static void main(String[] args) {
		Aluno aluno = new Aluno("Jose Carlos", 21, 242341);
		System.out.println(aluno.getNome());
	}
}
