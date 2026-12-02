package lista2.parte3;

public class Questão17 {
//	17. Sistema de Prioridades (Enum + Função) 
//	Crie um enum Prioridade (BAIXA=1, MEDIA=2, ALTA=3). Escreva uma função que recebe duas tarefas e retorna qual tem maior prioridade usando o valor numérico do enum.

	public enum Prioridade {
		BAIXA,
		MÉDIA,
		ALTA
	}
	
	public static String maiorPrioridade(Prioridade tarefa1, Prioridade tarefa2) {
		if (tarefa1.compareTo(tarefa2) > 0) {
			return String.format("A tarefa 1 (Prioridade %s) tem prioridade maior que a tarefa 2 (Prioridade %s).", tarefa1.toString(), tarefa2.toString());
		}
		else if (tarefa1.compareTo(tarefa2) == 0) {
			return String.format("A tarefa 1 (Prioridade %s) tem prioridade igual a tarefa 2 (Prioridade %s).", tarefa1.toString(), tarefa2.toString());
		} else {
			return String.format("A tarefa 2 (Prioridade %s) tem prioridade maior que a tarefa 1 (Prioridade %s).", tarefa2.toString(), tarefa1.toString());
		}
	}
	
	public static void main(String[] args) {
		System.out.println("Tarefa Baixa vs Tarefa Baixa:");
		System.out.println(maiorPrioridade(Prioridade.BAIXA, Prioridade.BAIXA));
		System.out.println();
		
		System.out.println("Tarefa Alta vs Tarefa Baixa:");
		System.out.println(maiorPrioridade(Prioridade.ALTA, Prioridade.BAIXA));
		System.out.println();

		System.out.println("Tarefa Baixa vs Tarefa Alta:");
		System.out.println(maiorPrioridade(Prioridade.BAIXA, Prioridade.ALTA));
		System.out.println();
	}
}
