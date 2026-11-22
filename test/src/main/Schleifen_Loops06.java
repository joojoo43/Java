package main;
import java.util.Scanner;
public class Schleifen_Loops06 {
 public  static void main(String[] args) {
	 
	 Scanner scanner = new Scanner(System.in);
	 
	 int k;
	 double p;
	 boolean nochmal;
	 
	
	do { 
	 
	 System.out.print("Gib bitte das Startkapital ein ( in €):");
	 k = scanner.nextInt();
	 System.out.print("Gib bitte den Prozentsatz ein:");
	 p = scanner.nextDouble();
	 
	 System.out.println("Ergebnis: Der Jahreszins beträgt " + (int)calculate(k, p)+ "€");
	 System.out.print("Willst Du einen weiteren Jahreszins berechnen (true, false)?: ");
	 nochmal = scanner.nextBoolean();
	} while(nochmal);
 }
	
 
 
 
 static double calculate(int k, double p) {
		return k * p/100;}
	
	 
 }

