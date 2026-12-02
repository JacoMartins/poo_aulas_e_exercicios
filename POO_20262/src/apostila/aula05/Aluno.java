package apostila.aula05;

public class Aluno {
	private int nota;
	
	Aluno (int nota) {
		if (nota > 10 || nota < 0) {
			System.out.println("Imposs�vel instanciar classe: A nota h� de estar no intervalo entre 0 e 10.");
		}
		
		this.nota = nota;
	}
	
	public void setNota(int nota) {
		if (nota > 10 || nota < 0) {
			System.out.println("Imposs�vel alterar nota: A nota h� de estar no intervalo entre 0 e 10.");
		}
		
		this.nota = nota;
	}
	
	public int getNota() {
		System.out.println(this.nota);
		return this.nota;
	}
	
	public static void main(String[] args) {
		Aluno Jaco = new Aluno(10);
		Jaco.setNota(0);
		Jaco.getNota();
	}
}
