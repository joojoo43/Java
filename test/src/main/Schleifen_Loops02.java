package main;
 import java.util.Scanner;
public class Schleifen_Loops02 {

	public void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Gib bitte eine ganze Zahl ein: ");
		
		int zahl = scanner.nextInt();
		int i;
		if( zahl == 1) {
			System.out.print("Die Zahl 1 ist keine Primzahl");
		}else{
			for(i = 2; i< zahl; i++){
		int rest = zahl % i;	
		if(rest != 0) {
		}else {
		break;
		}
		}
		if(i == zahl){
			System.out.print("Ergebnis: Die Zahl " + zahl + " ist eine Primzahl.");
		}else {
			System.out.print("Ergebnis: Die Zahl " + zahl + " ist keine Primzahl.");
		}
			
		
			}
		}
	}
