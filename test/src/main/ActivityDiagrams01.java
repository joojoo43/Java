package main;

import java.util.Scanner;
import java.util.Random;

public class ActivityDiagrams01 {

	 private static	Scanner sc = new Scanner(System.in);

	 private static int randomNumber;
	
	public static void main(String[] args) {
		
		Random random = new Random();
		randomNumber = random.nextInt(1, 100);
				
		play();
	}
	
	public static void play() {
		System.out.println(" Spieler 1, Name eingben: ");
		String name1 = sc.nextLine();
		
		System.out.println(" Spieler 2, Name eingeben: ");
		String name2 = sc.nextLine();
		
		boolean loop = true;
		
		while(loop){
			loop = move(name1);
			if(loop) {
				loop = move(name2);
			}
		}
	
		
	}
	
	public static boolean move(String name) {
		System.out.print(name + ", gebe deinen Tipp ab: ");
		int tipp1 = sc.nextInt();
		
		if(tipp1 < randomNumber) {
			System.out.println("Die gesuchte Zahl ist größer");
			return false;
		}else if(tipp1 > randomNumber) {
			System.out.println(" Die gesuchte Zahl ist kleiner");
			return false;
		}else {
			System.out.println("Richtig, das war die gesuchte Zahl");
			return true; 
		}
	}
}
