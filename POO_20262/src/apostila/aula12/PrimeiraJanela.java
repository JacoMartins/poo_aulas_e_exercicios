package apostila.aula12;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class PrimeiraJanela {
	public static void main(String[] args) {
		JFrame janela = new JFrame("Minha primeira janela");
		janela.setSize(320, 160);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLabel mensagem = new JLabel("Olá, mundo gráfico!");
		janela.add(mensagem);
		janela.setVisible(true); // sempre por último
	}
}