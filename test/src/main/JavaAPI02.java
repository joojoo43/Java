package main;
import java.util.Scanner;
public class JavaAPI02 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Gib bitte einen Wert für a ein: ");
		int a = scanner.nextInt();
		System.out.print("Gib bitte einen Wert für b ein: ");
		int b = scanner.nextInt();
		System.out.print("Gib bitte einen Wert für c ein: ");
		int c = scanner.nextInt();
		
		double ergebnis1 = 0;
		double ergebnis2 = 0;
		
		ergebnis1 = ((-b + Math.sqrt((Math.pow(b,2) - (4 * a * c)))) / (2 * a));
		ergebnis2 = ((-b - Math.sqrt((Math.pow(b,2) - (4 * a * c)))) / (2 * a));
		
		System.out.println( "x1 = " + ergebnis1);
		System.out.println( "x2 = " + ergebnis2);
		
	}

}
