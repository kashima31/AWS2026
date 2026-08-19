package jp.co.sfrontier.ss3.highandlow;

/**
 * トランプのカード情報を絵柄ごとに1～13保持するクラスであり、カードの表示用の値を提供する。<br>
 */
public class Card {
	public enum Suit {
		SPADE(1), DIA(2), CLUB(3), HEART(4),
		;

		private int val;

		private Suit(int val) {
			this.val = val;
		}

		public int getVal() {
			return val;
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

	public Suit getSuit() {
		return suit;
	}

	/**
	 * A,J,Q,Kには対応する文字列を返し、それ以外は数字を返す。。
	 * @return 表示用のカードの値
	 */
	public String displayNum() {
		switch (number) {
		case 1:
			return "A";
		case 11:
			return "J";
		case 12:
			return "Q";
		case 13:
			return "K";
		default:
			return String.valueOf(number);
		}

	}

}
