package apostila.aula08;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ProdutoPerecivel extends Produto {
	private CharSequence validade;
	
	public ProdutoPerecivel(String nome, double preco, String validade) {
		super(nome, preco);
		this.validade = validade;
	}
	
	public double getPrecoPertoDaValidade() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    LocalDate dataValidade = LocalDate.parse(this.validade, formatter);
	    LocalDate inicioDesconto = dataValidade.minusDays(20);

	    if (!LocalDate.now().isBefore(inicioDesconto)) {
	        return super.preco - super.preco * 0.20;
	    }
	    
	    return super.preco;
	}
	
	public static void main(String[] args) {
		ProdutoPerecivel leite = new ProdutoPerecivel("Leite", 6.49, "20/11/2026");
		System.out.println(leite.getPreco());
		System.out.println(leite.getPrecoPertoDaValidade());
	}
}
