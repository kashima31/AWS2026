package jp.co.sfrontier.ss3.highandlow;

import java.util.List;

import jp.co.sfrontier.ss3.highandlow.Player.Expectation;

/**
 * ハイアンドローゲームのディーラーを表す。<br>
 * <br>
 * カードを引く処理およびカードの大小比較を行う。<br>
 */
public class Dealer {
	/**
	 * 山札の一番上のカードを引く
	 * @param deck 山札
	 * @return 引いたカードを返す
	 */
	public static Card draw(List<Card> deck) {

		Card card = deck.remove(0);

		System.out.println(
				"引いたカードです。\n" +
						"-------------\n" +
						"| " + card.getSuit() + " | " + card.getDisplayValue() + " |\n" +
						"-------------");
		System.out.println();

		return card;

	}

	/**
	 * 親のカードと子のカードを比較し結果を返す
	 * @param parentCard 親のカード
	 * @param childCard 子のカード
	 * @return　比較結果
	 */
	public static Expectation comparison(Card parentCard, Card childCard) {

		int parentValue = getComparisonValue(parentCard);
		int childValue = getComparisonValue(childCard);

		if (childValue > parentValue) {
			System.out.println(parentCard.getDisplayValue() + " < " + childCard.getDisplayValue() + "なので子のカードのほうが大きいです");

			return Expectation.HIGH;
		} else if (childValue < parentValue) {
			System.out.println(parentCard.getDisplayValue() + " > " + childCard.getDisplayValue() + "なので子のカードのほうが小さいです");
			return Expectation.LOW;
		}
		System.out.println(parentCard.getDisplayValue() + " = " + childCard.getDisplayValue() + "なのでどちらのカードも同じ値です");
		return Expectation.EQUAL;

	}

	/**
	* カードの比較用の数値を取得する。
	* エース(A)は最も強いカードとして扱うため、14に変換して返す。
	*
	* @param card 比較対象のカード
	* @return 比較用の数値「Aは14、それ以外はカードの数字」
	*/
	private static int getComparisonValue(Card card) {
		return card.getNumber() == 1 ? 14 : card.getNumber();
	}

}
