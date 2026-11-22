package main;

import java.util.Scanner;

public class Operators01 {
	public static void main(String args[]) {
		
	Scanner scanner = new Scanner(System.in); 
		System.out.print("a: ");
	int a = scanner.nextInt();
		System.out.print("b: ");
	int b = scanner.nextInt();
		int ganzzahligerQuotient = a /b;
		System.out.println("Ganzzahliger Quotient von a/b: "+ ganzzahligerQuotient);
	int rest = a % b;
		System.out.println("Divisionsrest von a/b: " + rest);
		
		
	}

}
