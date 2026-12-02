package aula03;

public class B_PrecedenciasEOperadores {
	public static void main(String[] args) {
		int x = 3, y = 4, z = 5;
		boolean b1 = true, b2 = false;
		
		System.out.printf("[Zerado] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);
		
		x += y * z- 3;
		System.out.printf("[Apos mexer em X] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);

		y = x > y ? (z += 2) : (y -= 1);
		System.out.printf("[Apos mexer em Y] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);

		z = (b1 && !b2) ? (x / y + z) : (x % y + z);
		System.out.printf("[Apos mexer em Z] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);

		b1 = x > y && z < 10 || b2;
		System.out.printf("[Apos mexer em B1] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);

		b2 = !b1 && (x + y > z) ? true : false;		
		System.out.printf("[Apos mexer em B2] x: %d, y: %d, z: %d, b1: %b, b2: %b.", x, y, z, b1, b2);
		
//		x += 4 * 5 - 3; == 20
//	    y = 20 > 4 ? (5 += 2) : (4 -= 1); == 7
//		z = (true && !false) ? (20 / 7 + 5) : (20 % 7 + 5); == 9
//		b1 = 20 > 7 && 9 < 10 || false; == true
//		b2 = !true && (20 + 7 > 9) ? true : false; == false
	}
}
