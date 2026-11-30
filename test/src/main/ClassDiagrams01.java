package main;

import model.Dice;
import model.Player;

public class ClassDiagrams01 {
public static void main(String[] args) {
	
	Player player1 = new Player("Fabio");
	Player player2 = new Player("Jessica");
	
	Dice dice1 = new Dice(1);
	Dice dice2 = new Dice(2);
	
	dice1.rollTheDice();
	System.out.println(player1.getName() + " würfelt eine " + dice1.getValue());
	
	dice2.rollTheDice();
	System.out.println(player2.getName() + " würfelt eine " + dice2.getValue());
	
	if(dice1.getValue() > dice2.getValue()) {
		System.out.print(player1.getName() + " gewinnt");
	}else if(dice1.getValue() < dice2.getValue()) {
		System.out.print(player2.getName() + " gewinnt");
	}else {
		System.out.print("Unentschieden");
	}
}
}
