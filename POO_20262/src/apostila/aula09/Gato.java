package apostila.aula09;

public class Gato extends Animal {
	@Override
	public String emitirSom() {
		return "Miau";
	}
	
	public static void main(String[] args) {
		Gato marrie = new Gato();
		Cachorro lion = new Cachorro();
		
		System.out.println(marrie.emitirSom());
		System.out.println(lion.emitirSom());
	}
}
