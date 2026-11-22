package main;

public class Felder_Array02 {

	public static void main(String[] args) {
		
		int[] eingabe = {4, 8, 2, 6, 9, 1};
		int[] wechsel = new int[6];
		System.out.print("Eingabe: ");
		
		for(int i = 0; i < eingabe.length; i++) {
		System.out.print(eingabe[i] + " ");
		wechsel[wechsel.length-1-i] = eingabe[i];
		}
		System.out.println();
		System.out.print("Ausgabe: ");
		for(int i = 0; i< wechsel.length; i++) {
			System.out.print(wechsel[i] + " ");
		}
		
	}
	
	
		
		
		
}
	
