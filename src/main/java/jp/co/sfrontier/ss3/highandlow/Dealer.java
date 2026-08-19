package jp.co.sfrontier.ss3.highandlow;

import java.util.List;

/**
 * ハイアンドローゲームのディーラーを表す。<br>
 * <br>
 * カードを引く処理およびカードの大小比較を行う。<br>
 */
public class Dealer {
	/**
	 * 山札の一番上のカードを引く
	 * @param trump 山札
	 * @return 引いたカードを返す
	 */
	public static Card draw(List<Card> trump) {

		Card card = trump.remove(0);

		System.out.println(
				"引いたカードです。\n" +
						"-------------\n" +
						"| " + card.getSuit() + " | " + card.displayNum() + " |\n" +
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

		int parentValue = comparisonNum(parentCard);
		int childValue = comparisonNum(childCard);

		if (childValue > parentValue) {
			System.out.println(parentCard.displayNum() + " < " + childCard.displayNum() + "なので子のカードのほうが大きいです");

			return Expectation.HIGH;
		} else if (childValue < parentValue) {
			System.out.println(parentCard.displayNum() + " > " + childCard.displayNum() + "なので子のカードのほうが小さいです");
			return Expectation.LOW;
		}
		System.out.println(parentCard.displayNum() + " = " + childCard.displayNum() + "なのでどちらのカードも同じ値です");
		return Expectation.EQUAL;

	}

	/**
	* カードの比較用の数値を取得する。
	* エース(A)は最も強いカードとして扱うため、14に変換して返す。
	*
	* @param card 比較対象のカード
	* @return 比較用の数値「Aは14、それ以外はカードの数字」
	*/
	private static int comparisonNum(Card card) {
		return card.getNumber() == 1 ? 14 : card.getNumber();
	}

}
