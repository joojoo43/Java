package model;
import java.util.ArrayList;
import java.util.Random;
public class SkatCardDeck {

	private final ArrayList<SkatCard> skatCards;
	
	public SkatCardDeck() {
		skatCards = new ArrayList<>();
		for(SkatCardColor color : SkatCardColor.values()) {
			for(SkatCardValue value: SkatCardValue.values()) {
				skatCards.add(new SkatCard(color, value));
			}
		}	
	}
	
	public ArrayList<SkatCard> getSkatCards(){
		return skatCards;
	}
	
	public void ShuffleSkatCards() { // Wir machen einen neuen Zufallsgenerator der in der Schleife für sehr viele Durchgänge auf ein zufälliges 
									// Element zugreift dieses löscht und wieder einfügt, somit wird das Kartendeck durchgemischt 
		Random random = new Random(); //neuer Generator
		
		for (int i = 0; i< 1000000; i++) { //Schleife für sehr viele Durchgänge 
			Integer index= random.nextInt(skatCards.size()); //mithilfe des Scanners auf die ArrayList zugreifen und ein Index abspeichern der als random 
			SkatCard skatCard = skatCards.get(index);		// Zahl abgespeichert wird. -> eine neue Skatecard bilden und auf die Arrayliste mithilfe des Index zugreifen
			skatCards.remove(skatCard);						// diese Karte löschen 
			skatCards.add(skatCard);						// Karte neu hinzufügen 
		}
		
	}
	
}
