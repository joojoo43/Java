package main;

import java.util.Scanner;
public class Schleifen_Loops03 {
	public void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		String zeichenkette;
		char zeichen;
		int zähler = 0;
		
		System.out.print("Gib bitte eine Zeichenkette ein: ");
		zeichenkette = scanner.nextLine();
		System.out.print("Gib bitte das zu analysierende Zeichen ein: ");
		zeichen = scanner.next().charAt(0);
		
		for(int i = 0; i < zeichenkette.length(); i++) {
			
			if(zeichenkette.charAt(i) == zeichen){
				zähler++;
			}
		}
		double prozent = zähler * 100 / zeichenkette.length();
		
		System.out.println("Absoluter Anteil: " + zähler);
		
		System.out.println("Prozentualer Anteil:" + prozent + "%");
		
		
		
		
	}
}
