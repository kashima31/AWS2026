package jp.co.sfrontier.ss3.highandlow;

public class Card {
	public enum Suit{
		SPADE(1),
		DIA(2),
		CLUB(3),
		Heart(4),
		;
		
		private int val;
		
		private Suit(int val) {
			this.val = val;
		}

		public int getVal() {
			return val;
		}

		public void setVal(int val) {
			this.val = val;
		}
		
	}
	
	private Suit suit;
	
	private int number;
	
	public Card(Suit suit, int number) {
		super();
		this.suit = suit;
		this.number = number;
		
		
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public Suit getSuit() {
		return suit;
	}

	public void setSuit(Suit suit) {
		this.suit = suit;
	}
	
	public static String DisplayNum(Card card) {
		int number = card.getNumber();
		switch(number){
			case 1:
				return "A";
			case 11:
				return "J";
			case 12:
				return "Q";
			case 13:
				return "K";
			
		}
		return String.valueOf(card.getNumber());
	}
	

}
