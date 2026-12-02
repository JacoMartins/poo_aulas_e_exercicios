package lista2.parte3;

import java.util.Scanner;

public class Questão14 {
//	14. Menu com Enum (switch-case + enum)
//	Crie um enum OpcaoMenu (ADICIONAR, REMOVER, LISTAR, SAIR). Implemente um menu que usa switch-case com o enum para executar diferentes ações.

	public enum OpcaoMenu {
		ADICIONAR,
		REMOVER,
		LISTAR,
		SAIR
	}
	
	public static void listarMenu(OpcaoMenu ultimaOpcaoSelecionada) {
		System.out.printf("MENU SYSTEM 1.0 - Ultima Opção Selecionada: %s.\n", ultimaOpcaoSelecionada);
		System.out.println();
		
		for (int i = 0; i < OpcaoMenu.values().length; i++) {
			System.out.printf("[%d] %s\n", i + 1, OpcaoMenu.values()[i]);
		}
	}
	
	public static void main(String[] args) {
		OpcaoMenu seletorDeOpcao = OpcaoMenu.values()[2];
		Scanner scanner = new Scanner(System.in);
		
		listarMenu(seletorDeOpcao);
		
		while (seletorDeOpcao != OpcaoMenu.SAIR) {
			System.out.println();
			System.out.printf("Insira o número ao lado da opcão que deseja selecionar: ");
			
			int opcaoSelecionada = scanner.nextInt() - 1;
			
			System.out.println();
			
			seletorDeOpcao = OpcaoMenu.values()[opcaoSelecionada];
			
			switch (seletorDeOpcao) {
				case ADICIONAR -> System.out.println("Adicionar");
				case REMOVER -> System.out.println("Remover");
				case LISTAR -> {
					listarMenu(seletorDeOpcao);
				}
				case SAIR -> {
					System.out.println("Encerrando o programa MENU SYSTEM...");
					break;
				}
			}
		}
		
		scanner.close();
	}
}
