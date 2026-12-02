package main;
import model.SkatCardDeck;
import java.util.ArrayList;
import model.SkatCard;
public class ClassDiagrams05 {

	public static void main(String[] args) {
		
		SkatCardDeck deck = new SkatCardDeck();
		
		deck.ShuffleSkatCards();
	
		ArrayList<SkatCard> skatCards = deck.getSkatCards();
		
		for(SkatCard skatCard : skatCards) {
		System.out.println(skatCard.getCardDescription());
		}
	}
	
	
}