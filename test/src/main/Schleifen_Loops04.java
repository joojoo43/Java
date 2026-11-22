package main;
import java.util.Scanner;
public class Schleifen_Loops04 {
	public void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		String ersteZeichenkette;
		String zweiteZeichenkette;
		
		System.out.print(" Gib bitte die erste Zeichenkette ein: ");
		ersteZeichenkette = scanner.nextLine();
		System.out.print(" Gib bitte die zweite Zeichnkette ein: ");
		zweiteZeichenkette = scanner.nextLine();
		
		boolean identical = true;
		
		if(ersteZeichenkette.length() != zweiteZeichenkette.length()) {
			
			identical = false;
		}
		
		if (identical) {
			for(int i = 0; i < ersteZeichenkette.length(); i++) {
				
				char char1 = ersteZeichenkette.charAt(i);
				char char2 = zweiteZeichenkette.charAt(i);
				char1 = Character.toUpperCase(char1);
				char2 = Character.toUpperCase(char2);
				
				if(char1 != char2) {
					identical = false;
					break;
				}
				
			}
		
		}
		if(identical) {
			System.out.print("Ergebnis: Die eingegebenen Zeichenketten sind identisch");
		}else {
			System.out.print("Ergebnis: Die eingegebenen Zeichenketten sind nicht identisch");
		}
			
			
		}
	}
