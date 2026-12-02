package apostila.aula12;

import javax.swing.*;

public class JanelaComCampos {
	public static void main(String[] args) {
		JFrame janela = new JFrame("Questao 2");
		janela.setSize(300, 150);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel painel = new JPanel();
		painel.add(new JLabel("Entrada:"));
		painel.add(new JTextField(15));
		painel.add(new JButton("Enviar"));
		janela.add(painel);
		janela.setVisible(true);
	}
}
