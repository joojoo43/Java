package main;

public class Felder_Arrays04 {

	public static void main(String[] args) {
	
		
		int[] ersteZahl = {1, 0, 0, 1, 0, 1, 1, 0};
		int[] zweiteZahl = {0, 1, 1, 0, 0, 1, 0, 1};
		
		int[] ergebnis = new int[ersteZahl.length];
		int mitnehmen = 0;
		int total = 0;
		
		for(int i = ergebnis.length -1; i >= 0; i--) {
			
		total = ersteZahl[i] + zweiteZahl[i] + mitnehmen;
			if(total>1) {
				if(i == 0) {
					System.out.println("Überlauf");
					return;
				}else {
					ergebnis[i] = ((total== 2)? 0:1);
					mitnehmen= 1;
				}
			}else {
				ergebnis[i] = total;
				mitnehmen = 0;
			}
			}
		System.out.print("   ");	
		for( int i = 0; i < ersteZahl.length; i++) {
			System.out.print(ersteZahl[i]);
		}
		System.out.println();
		System.out.print(" + ");
		for( int i = 0; i < zweiteZahl.length; i++) {
			System.out.print(zweiteZahl[i]);
		}
		System.out.println();
		System.out.print(" = ");
		for( int i = 0; i < ergebnis.length; i++) {
			System.out.print(ergebnis[i]);
		}

	}
}