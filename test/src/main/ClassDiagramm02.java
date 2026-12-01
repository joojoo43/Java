package main;
import java.util.ArrayList;
import model.Dice;
import model.DiceGame;
import model.Player;
public class ClassDiagramm02 {

	public static void main(String[] args) {
		
	ArrayList<Player> players = new ArrayList<>();
	
	players.add(new Player("Jessi"));
	players.add(new Player("Johanna"));
	
	DiceGame diceGame = new DiceGame(players);
	
	diceGame.start();
		
		
		
	}
}
