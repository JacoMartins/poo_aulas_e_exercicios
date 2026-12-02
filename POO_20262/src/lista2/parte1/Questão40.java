package lista2.parte1;

public class Questão40 {
//	40. Como percorrer todos os valores de um enum usando o método values()?
//	R => Usando a propriedade length do método values() para obter o inteiro necessário para a condição do laço de repetição,
//		 depois percorrendo o array e imprimindo.
	
	public enum CopasDoMundo {
		Copa1998,
		Copa2002,
		Copa2006,
		Copa2010,
		Copa2014,
		Copa2018,
		Copa2022,
		Copa2026,
		Copa2030
	}
	
	public static void main(String[] args) {
		for (int i = 0; i < CopasDoMundo.values().length; i++) {
			System.out.println(CopasDoMundo.values()[i]);
		}
	}
}
