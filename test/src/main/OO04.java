package main;
import model.Dice;
import java.util.ArrayList;


public class OO04 {
 public static void main(String[] args) {
	 
	 ArrayList<Dice> dices = new ArrayList<>();
	
	 for (int i = 1; i<6; i++) {
		 
		 Dice dice = new Dice(i);
		 dices.add(dice);
		 
	 }
	 
	 System.out.println("ID - Würfelwert");
	 for (int i = 0; i < dices.size(); i++) {
		 Dice dice = dices.get(i);
		 dice.rollTheDice();
		 System.out.println(dice.getId() + " - " + dice.getValue());
		 
	 }
	 }
 }
