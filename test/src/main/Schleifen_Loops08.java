package main;
 import java.util.Scanner;
public class Schleifen_Loops08 {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int start = 0;
		float p = 0;
		int jahre = 0 ;
		boolean nochmal = true;
		
		
		do {
			System.out.print("Gib bitte das Startkapital ein (in Euro): ");
			start = scanner.nextInt();
			System.out.print("Gib bitte den Prozentsatz ein: ");
			p = scanner.nextFloat();
			System.out.print("Gib bitte die Anzahl der Jahre ein: ");
			jahre = scanner.nextInt();
			System.out.println("Ergebnis: Das Endkapital beträgt " + (int) calculate(start, p, jahre) + " Euro");
			System.out.print("Willst Du eine weitere Zinsrechnung durchführen (true, false)?:");
			nochmal = scanner.nextBoolean();
			
		}while(nochmal);
		
	}
	static double calculate(int start, float p, int jahre) {
		double endkapital = 0;
		if(jahre == 0) {
			return start;
		}else{
			return calculate(start, p, jahre -1)* (1+p/100);
		}
		}
	}