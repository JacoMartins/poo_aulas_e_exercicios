package apostila.aula12;

import javax.swing.*;

public class Biblioteca {
	public static void main(String[] args) {
		JFrame janela = new JFrame("Biblioteca");
		janela.setSize(400, 200);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLabel mensagem = new JLabel("Bem vindo!");
		janela.add(mensagem);
		janela.setVisible(true);
	}
}
