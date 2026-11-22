package main;
 import model.Dice;
public class OO03 {
 public static void main(String[] args) {
	Dice dice = new Dice(1);
	
	System.out.println("ID - Würfelwert");
	for( int i = 0; i<5; i++) {
		
	dice.rollTheDice();
	System.out.println(dice.getId() + " - " + dice.getValue());
	}
	
}
}