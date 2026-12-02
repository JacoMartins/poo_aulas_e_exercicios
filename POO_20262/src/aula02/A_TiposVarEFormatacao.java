package aula02;

public class A_TiposVarEFormatacao {
	public static void main(String args[]) {
		byte b = 127;
		float f = (float) (1.44f * Math.pow(10, 6));
		double d = 3.454 * Math.pow(10, -2);
		boolean bl = true;
		char c = 'o';
		
		System.out.println("b: " + b);
		b++;
		System.out.println("b: " + b);
		
		System.out.println("\nf: " + f);
		System.out.println("d: " + d);
		System.out.println("bl: " + bl);
		System.out.println("c: " + c);
	}
}
