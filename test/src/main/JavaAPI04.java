package main;
import java.util.Scanner;

public class JavaAPI04 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

	System.out.print("Gib bitte einen Wert zwischen -1 und -32.768 ein: ");
	short zahl = scanner.nextShort();
	
	System.out.println(" Ergebnis : Der vorzeichenfreie Dezimalwert beträgt " + Short.toUnsignedInt(zahl));
	
}
}