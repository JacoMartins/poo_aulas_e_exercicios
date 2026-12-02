package apostila.aula02;

public class Produto {
	String nome;
	int cod;
	
	public static void main(String[] args) {
		Produto[] produtos = {
			new Produto(),
			new Produto(),
			new Produto()
		};
		
		produtos[0].nome = "Aspirador de pó";
		produtos[0].cod = 150;
		
		produtos[1].nome = "Liquidificador";
		produtos[1].cod = 172;
		
		produtos[2].nome = "Pá de vassoura";
		produtos[2].cod = 324;
		
		System.out.printf("%d produtos encontrados no array produtos.\n", produtos.length);
		
		for (Produto produto : produtos) {
			System.out.printf("Nome do produto cód %d: %s.\n", produto.cod, produto.nome);
		}
	}
}
