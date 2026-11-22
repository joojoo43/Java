package main;

import java.util.Random;
import java.util.Scanner;

public class KillTeam {

	public static void main(String[] args) {
	// Spieler	
		Scanner scanner = new Scanner(System.in);
		Random random = new Random(); 
		
	//kämpfer	
		String nameSpieler1;
		String nameSpieler2;
		
		String nameKämpfer1;
		String nameKämpfer2;
		int lPK1;
		int lPK2; 
		
	// Würfel	
		
		int diceValue10ofPlayer1;
		int diceValue20ofPlayer1;
		int diceValue30ofPlayer1;
		int diceValue40ofPlayer1;
		int diceValue50ofPlayer1;
		int diceValue10ofPlayer2;
		int diceValue20ofPlayer2;
		int diceValue30ofPlayer2;
		int diceValue40ofPlayer2;
		int diceValue50ofPlayer2;
		
		
		//Wertzuweisung
		System.out.print("Spieler 1, Name eingeben: ");
			nameSpieler1 = scanner.nextLine();
		System.out.print("Spieler 2, Name eingeben: ");
			nameSpieler2 = scanner.nextLine();
		System.out.print("Spieler 1,  Kämpfer 1, Name eingeben: ");
			nameKämpfer1 = scanner.nextLine();
		System.out.print("Spieler 2,  Kämpfer 1, Name eingeben: ");
			nameKämpfer2 = scanner.nextLine();
		System.out.print("Spieler 1,  Kämpfer 1, LP eingeben: ");
			lPK1 = scanner.nextInt();
		System.out.print("Spieler 2,  Kämpfer 1, LP eingeben: ");
			lPK2 = scanner.nextInt();
		
		System.out.println();
		System.out.println("*---------*");
		System.out.println("* Zug 1 *");
		System.out.println("*---------*");
		System.out.println();
		
		System.out.println("Kämpfer von: " + nameSpieler1 + " ; " + nameKämpfer1 + " ( " + lPK1 + " LP)");
		System.out.println("Kämpfer von: " + nameSpieler2 + " ; " + nameKämpfer2 + " ( " + lPK2 + " LP)");
		System.out.println();
		
		System.out.println(nameKämpfer1 + " greift " + nameKämpfer2 + " an. ");
			diceValue10ofPlayer1 = random.nextInt(1,7);
			diceValue20ofPlayer1 = random.nextInt(1,7);
			diceValue30ofPlayer1 = random.nextInt(1,7);
			diceValue40ofPlayer1 = random.nextInt(1,7);
		
		
		System.out.println(nameKämpfer1 + " würfelt " + diceValue10ofPlayer1 + " , " + diceValue20ofPlayer1 + " , " + diceValue30ofPlayer1 + " und " + diceValue40ofPlayer1 + ".");
	int totalHits = diceValue10ofPlayer1 + diceValue20ofPlayer1 + diceValue30ofPlayer1 + diceValue40ofPlayer1;
		System.out.println(nameKämpfer1 + " erzielt " + totalHits + ".");
		
		diceValue10ofPlayer2 = random.nextInt(1,7);
		diceValue20ofPlayer2 = random.nextInt(1,7);
		diceValue30ofPlayer2 = random.nextInt(1,7);
		
		System.out.println(nameKämpfer2 + " würfelt " + diceValue10ofPlayer2 + " , " + diceValue20ofPlayer2 + " und " + diceValue30ofPlayer2 + ".");
	int totalBlocks = diceValue10ofPlayer2 + diceValue20ofPlayer2 + diceValue30ofPlayer2;
		System.out.println(nameKämpfer2 + " erzielt " + totalBlocks + " Blocks. ");
	int schaden = totalHits - totalBlocks;
	lPK2 = lPK2 - schaden;
		System.out.println(nameKämpfer2 + " erleidet " + schaden + " Schaden und hat noch " + lPK2 + " LP. ");
		
		System.out.println();
		System.out.println("*---------*");
		System.out.println("* Zug 2 *");
		System.out.println("*---------*");
		System.out.println();
	
		System.out.println("Kämpfer von: " + nameSpieler1 + " ; " + nameKämpfer1 + " ( " + lPK1 + " LP)");
		System.out.println("Kämpfer von: " + nameSpieler2 + " ; " + nameKämpfer2 + " ( " + lPK2 + " LP)");
		System.out.println();
		
		System.out.println(nameKämpfer2 + " greift " + nameKämpfer1 + " an. ");
		diceValue10ofPlayer2 = random.nextInt(1,7);
		diceValue20ofPlayer2 = random.nextInt(1,7);
		diceValue30ofPlayer2 = random.nextInt(1,7);
		diceValue40ofPlayer2 = random.nextInt(1,7);
	
	
	System.out.println(nameKämpfer2 + " würfelt " + diceValue10ofPlayer2 + " , " + diceValue20ofPlayer2 + " , " + diceValue30ofPlayer2 + " und " + diceValue40ofPlayer2 + ".");
 totalHits = diceValue10ofPlayer2 + diceValue20ofPlayer2 + diceValue30ofPlayer2 + diceValue40ofPlayer2;
	System.out.println(nameKämpfer2 + " erzielt " + totalHits + ".");
	
	diceValue10ofPlayer1 = random.nextInt(1,7);
	diceValue20ofPlayer1 = random.nextInt(1,7);
	diceValue30ofPlayer1 = random.nextInt(1,7);
	
	System.out.println(nameKämpfer1 + " würfelt " + diceValue10ofPlayer1 + " , " + diceValue20ofPlayer1 + " und " + diceValue30ofPlayer1 + ".");
 totalBlocks = diceValue10ofPlayer1 + diceValue20ofPlayer1 + diceValue30ofPlayer1;
	System.out.println(nameKämpfer1 + " erzielt " + totalBlocks + " Blocks. ");
schaden = totalHits - totalBlocks;
lPK1 = lPK1 - schaden;
	System.out.println(nameKämpfer1 + " erleidet " + schaden + " Schaden und hat noch " + lPK1 + " LP. ");
	}
}
