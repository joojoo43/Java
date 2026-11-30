package main;
import model.Creature;
import model.CreatureGame;
public class ClassDiagrams03 {
public static void main(String[] args) {
	
	Creature creature1 = new Creature("Pikachu", 3 , 20);
	Creature creature2 = new Creature("Evoli", 3
			,20);
	CreatureGame game = new CreatureGame(creature1, creature2);
	game.simulateFight();
}
}
