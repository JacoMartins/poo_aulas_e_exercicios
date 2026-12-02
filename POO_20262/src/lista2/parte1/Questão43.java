package lista2.parte1;

public class Questão43 {
//	43. Crie um enum NivelDificuldade (FACIL, MEDIO, DIFICIL) e adicione um construtor que atribui pontos a cada nível.
	
	enum NívelDificuldade {
		FÁCIL(1),
		MÉDIO(3),
		DIFÍCIL(7);
		
		private final int pontos;
		
		NívelDificuldade(int pontos) {
			this.pontos = pontos;
		}
	}
	
	public static void main(String[] args) {
		
	}
}
