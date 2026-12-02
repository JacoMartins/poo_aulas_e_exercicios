package lista2.parte3;

import java.util.Scanner;

public class Questão15 {
//	15. Validador de Senha (Função + Operador Ternário)
//	Escreva uma função que valida uma senha: deve ter no mínimo 8 caracteres. Use operador ternário para retornar "Senha válida" ou "Senha inválida".
	
	public static String validarSenha(String senha) {
		return senha.length() >= 8 ? "Parabéns, senha válida!" : "Senha inválida, tente novamente.";
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Insira uma senha (deve ter 8 dígitos ou mais):");
		String senhaSubmetida = scanner.nextLine();
		
		scanner.close();
		
		System.out.println(
			validarSenha(senhaSubmetida)
		);
	}
}
