package apostila.aula13;

public class Main {
	public static void autenticarLista(Autenticavel[] autenticaveis) {
		for (Autenticavel a : autenticaveis) {
			if(a.autenticar(a.getCredencial())) {				
				System.out.println(a.getNome() + " autenticado :)");
			} else {
				System.out.println(a.getNome() + " não autenticado");
			}
		}
	}
	
	public static void main(String[] args) {
		Autenticavel[] listaParaAutenticar = {
			new Dispositivo("iPhone de João", "349213"),
			new Dispositivo("A54 de Luisa", "112444"),
			new Usuario("Carlos", "3dls#e`"),
		};
		
		autenticarLista(listaParaAutenticar);
	}
}
