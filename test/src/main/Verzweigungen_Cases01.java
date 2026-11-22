package main;
 import java.util.Scanner;
public class Verzweigungen_Cases01 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		int ganzeZahl;
		int rechnung;
		
		System.out.println("Gib bitte eine ganze Zahl ein: ");
		ganzeZahl = scanner.nextInt();
		
		rechnung = ganzeZahl % 2;
		
		if(rechnung == 0) {
			System.out.print("Ergebnis: Die eingegebene Zahl ist gerade");
		}else {
			System.out.print("Ergebnis: Die eingegebene Zahl ist ungerade");
		}
	
		
	}
}
