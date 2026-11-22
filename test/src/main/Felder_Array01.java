package main;

public class Felder_Array01 {
	
	public static void main(String[] args) {
	
	int[] powerOfTwo = new int[16];
	
	for(int i = 0; i < powerOfTwo.length; i++) {
		
		powerOfTwo[i] = (int) Math.powExact(2,  i);
		
	}
	
	System.out.println("Zweierpotenzen: ");
	for (int i= 0; i < powerOfTwo.length; i++) {
		System.out.println(powerOfTwo[i]);
	}

}
}