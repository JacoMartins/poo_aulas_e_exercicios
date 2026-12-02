package lista2.parte1;

public class Questão41 {
//	41. Escreva um enum StatusPedido com valores PENDENTE, PROCESSANDO, ENVIADO e ENTREGUE. Adicione um método que retorna uma descrição para cada status.

	enum StatusPedido {
		PENDENTE,
		PROCESSANDO,
		ENVIADO,
		ENTREGUE
	}
	
	public static String descriçãoStatus(StatusPedido status) {
		switch (status) {
			case PROCESSANDO: return "O seu pedido está sendo processado pela distribuidora.";
			case ENVIADO: return "Seu pedido foi enviado. Fique ligado.";
			case ENTREGUE: return "O pedido foi entregue na porttaria";
			default: return "O pedido tem pendências a serem resolvidas";
		}
	}
	
	public static void main(String[] args) {
		
	}
}
