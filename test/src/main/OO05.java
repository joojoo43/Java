package main;

import model.Dice;
import model.DiceCup;
import java.util.ArrayList;

public class OO05 {

	public static void main(String[] args) {
		
		DiceCup diceCup = new DiceCup();
		ArrayList<Dice> dices = new ArrayList<>();
		
		for(int i = 1; i < 6; i++) {
			Dice dice = new Dice(i);
			dices.add(dice);
			
		}
		
		System.out.println("ID - Würfelwert");
		for (int i =1; i < 6; i++) {
			System.out.println("Wurf " + i);
			diceCup.rollTheDices(dices);
		}
	}	
}
