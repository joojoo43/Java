package model;
import java.util.ArrayList;
import java.util.Scanner;

public class DiceGame {

	
	private DiceCup diceCup;
	private int numberOfActivePlayers;
	private ArrayList<Dice> dices;
	private ArrayList<Player> players;
	private Scanner scanner;
	
	public DiceGame(ArrayList<Player> players) {
		
		diceCup = new DiceCup();
		dices = new ArrayList <>();
		this.players = players;
		scanner = new Scanner(System.in);
		for (Player player : players) {
			player.setActive(true);
		}
		
		numberOfActivePlayers = players.size();
	}
		public void start() {
			while (numberOfActivePlayers >= 1){
				for(Player player :players) {
					if(player.isActive()) {
						move(player);
					}
				}
			}
			
			Player bestPlayer = players.get(0);
			for (Player player :players) {
				if(player.getScore()> bestPlayer.getScore()) {
					bestPlayer = player;
				}
			}
			
		System.out.println("Der Sieger heißt " + bestPlayer.getName() + " und hat " + bestPlayer.getScore() + " Punkte");
		
		}
		private void move(Player player) {
		
			
			System.out.println(player.getName() + " hat aktuell " + player.getScore() + " Punkte");
			if(player.getSpecialAvailable()) {
			System.out.println(player.getName() + " möchtest du einmalig Spezialwürfel verwenden (true, false)?:");
			boolean specialwurf = scanner.nextBoolean();
			if(specialwurf) {
				System.out.println(player.getName() + " welche Spezialwürfe möchtest Du verwenden 1=(4-5-6Würfel, 2=1-2-3-Würfel)? :");
				int zahl = scanner.nextInt();
				if(zahl == 1) {
					dices.add(new HighValueDice(4));
					dices.add(new HighValueDice(5));
					dices.add(new HighValueDice(6));
				}else {
					dices.add(new LowValueDice(7));
					dices.add(new LowValueDice(8));
					dices.add(new LowValueDice(9));
				}
				player.setSpecialAvailable(false);
			
			}else {
				dices.add(new Dice(1));
				dices.add(new Dice(2));
				dices.add(new Dice(3));
			}
		}else {
			dices.add(new Dice(1));
			dices.add(new Dice(2));
			dices.add(new Dice(3));
		}
		System.out.print(player.getName() + ", möchtest Due wuerfeln (true, false)?: ");
			if (scanner.nextBoolean()) {
				diceCup.rollTheDices(dices);
				int score = 0;
				for (Dice dice : dices) {
					score += dice.getValue();
				}
				
				System.out.println(player.getName() + " hat " + score + " Punkte");
				player.setScore(player.getScore() + score);
				System.out.println(player.getName() + " hat insgesamt" + player.getScore() + " Punkte");
				if(player.getScore() > 50) { 
				player.setScore(0);
				player.setActive(false);
				numberOfActivePlayers--;
				
			}
		} else {
			player.setActive(false);
			numberOfActivePlayers--;
		}
	System.out.println();
	dices.clear();
	}
}