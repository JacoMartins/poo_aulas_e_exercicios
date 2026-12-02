package apostila.aula08;

public class Diretor extends Gerente {
	protected String[] setores;
	
	public Diretor(String nome, double salario, int senha, String ...setores) {
		super(nome, salario, senha);
		this.setores = setores;
	}
	
	
}
