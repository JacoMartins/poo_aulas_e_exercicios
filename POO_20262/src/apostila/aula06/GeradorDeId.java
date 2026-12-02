package apostila.aula06;

public class GeradorDeId {
	static int currentId = 1;
	
	static int próximo(){
		int nextId = currentId++;
		return nextId;
	}
}
