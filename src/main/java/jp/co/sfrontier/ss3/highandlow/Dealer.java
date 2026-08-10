package jp.co.sfrontier.ss3.highandlow;

import java.util.List;

/**
 * 1.山札の一番上を引く
 * 2.引いたカードに比較を行う
 */
public class Dealer {
	/**
	 * 山札の一番上のカードを引く
	 * @param trump 山札
	 * @return 引いたカードを返す
	 */
	public static Card drow(List<Card> trump) {
		
		Card card = trump.remove(0);
		
		System.out.println("引いたカードは" + card.getSuit() + "の" + Card.DisplayNum(card));
		System.out.println();
		
		return card;
		
	}
	
	/**
	 * 親のカードと子のカードを比較し結果を返す
	 * @param parentCard 親のカード
	 * @param chaildCard 子のカード
	 * @return　比較結果
	 */
	public static Expectation Comparison (Card parentCard ,Card childCard) {
		
		int parent = ComparisonNum(parentCard);
		int child = ComparisonNum(childCard);
		
		if(child >= parent) {
			System.out.println("子のカードのほうが大きいです");
			
			return Expectation.HIGH;
		}else if(child <= parent) {
			System.out.println("子のカードのほうが小さいです");
			return Expectation.LOW;
		}
		System.out.println("どちらのカードも同じ値です");
		return Expectation.EQUAL;
		
	}
	
	/**
	* カードの比較用の数値を取得する。
	* エース(A)は最も強いカードとして扱うため、14に変換して返す。
	*
	* @param card 比較対象のカード
	* @return 比較用の数値「Aは14、それ以外はカードの数字」
	*/
	private static int ComparisonNum(Card card) {
		if (card.getNumber() == 1) {
			return 14;
		}

		return card.getNumber();
	}
	
	/**
	* カードの数値を表示用の値に変換する。
	*
	* @param card 比較対象のカード
	* @return 表示用の値を返す
	*/
	
	
	

}
