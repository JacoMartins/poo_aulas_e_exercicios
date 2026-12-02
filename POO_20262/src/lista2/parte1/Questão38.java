package lista2.parte1;

public class Questão38 {
//	38. Escreva um enum Prioridade com valores BAIXA, MEDIA e ALTA. Adicione um atributo inteiro para cada nível.

	public enum Prioridade {
		BAIXA(1),
		MÉDIA(2),
		ALTA(3);
		
		private final int valor;
		
		Prioridade(int valor) {
			this.valor = valor;
		}
		
		public int getValor() {
			return valor;
		}
	}
}
