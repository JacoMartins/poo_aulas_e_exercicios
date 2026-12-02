package apostila.aula07;

import java.util.ArrayList;
import java.util.List;

public class Turma {
	public static int turmaCounting;
	private int id;
	List<Aluno> alunos = new ArrayList<Aluno>();
	
	public Turma() {
		this.id = turmaCounting;
		turmaCounting++;
	}
	
	public void matricular(Aluno aluno) {
		alunos.add(aluno);
		System.out.println("Aluno matriculado com sucesso!");
	}
	
	public void listarNomes() {
		alunos.forEach(aluno -> 
			System.out.println(aluno.getNome())
		);
	}
	
	public static void main(String args[]) {
		Turma turma1 = new Turma();
		Aluno aluno1 = new Aluno("Anderson");
		Aluno aluno2 = new Aluno("Jales");
		Aluno aluno3 = new Aluno("Gabriela");
		Aluno aluno4 = new Aluno("Suelen");
		Aluno aluno5 = new Aluno("Wilson");
		
		turma1.matricular(aluno1);
		turma1.matricular(aluno2);
		turma1.matricular(aluno3);
		turma1.matricular(aluno4);
		turma1.matricular(aluno5);
		
		turma1.listarNomes();
	}
}
