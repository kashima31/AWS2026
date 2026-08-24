package jp.co.sfrontier.ss3.highandlow;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

import jp.co.sfrontier.ss3.highandlow.Card.Suit;
import jp.co.sfrontier.ss3.highandlow.Player.Expectation;

/**
 * AWS課題.1<br>
 * ハイアンドローのゲーム進行する。<br>
 * 
 * 山札の作成、プレイヤーの予想の入力、ゲームの結果をCSVファイルにUTF-8の形式で記録を行う。<br>
 * 
 * @param
 * 
 */
public class Kadai1 {

	static int winCount = 0;

	public static List<Card> deck = new ArrayList<>();

	private static Expectation expectation = null;
	
	/**
	 * @param args 対戦記録のパス
	 */
	public static void main(String[] args) {

		//ゲームで使用する山札を用意する
		init();

		System.out.println("""
				----------------------------
				| ルール説明               |
				----------------------------
				| 次に引くカードが         |
				| 親のカードより           |
				| 大きい・等しい・小さいの |
				| どれかを予想します       |
				|                          |
				| 予想が当たれば勝ち       |
				| 外れたら負けです         |
				|                          |
				| Aが一番強い数字です      |
				----------------------------
				""");

		Card parentCard = null;
		for (;;) {
			parentCard = play(parentCard, args[0]);

			if (!isContinue()) {
				break;
			}

			if ((parentCard == null && deck.size() < 2)
					|| (parentCard != null && deck.size() < 1)) {

				deck.clear();

				System.out.println("""
						----------------------
						|                    |
						|山札を元に戻しますね|
						|                    |
						----------------------
						""");

				init();
			}

		}

		//終了処理を行う
		finish();

	}

	/**
	 * ゲームの対戦結果をCSVファイルに記録する。
	 * ファイルが指定したディレクトリ内に存在しない場合は新規で作成する。
	 */
	private static void record(String path, Card parentCard, Card childCard, String result) {

		int year = LocalDateTime.now().getYear();
		int month = LocalDateTime.now().getMonthValue();
		int day = LocalDateTime.now().getDayOfMonth();

		try (BufferedWriter bufferfw = Files.newBufferedWriter(Paths.get(path), StandardCharsets.UTF_8,
				StandardOpenOption.CREATE,StandardOpenOption.APPEND);) {

			bufferfw.append(String.valueOf(year));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(month));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(day));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(parentCard.getSuit() + "," + parentCard.getDisplayValue()));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(childCard.getSuit() + "," + childCard.getDisplayValue()));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(result));
			bufferfw.newLine();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	/**
	 * プレイヤーに次引くカードが親のカードより大きい、小さい、等しいのかを予想をさせ、入力をさせる
	 * @return expectation プレイヤーが入力した予想
	 */
	private static Expectation playerScanner() {

		int value = 0;

		Scanner scanner = new Scanner(System.in);
		System.out.println("次のカードは現在のカードと比べてどうなるか予想してください。");
		System.out.println("""
				-------------------------------------
				| 次のカードは現在のカードと比べて  |
				| どうなるか予想してください。      |
				-------------------------------------
				| 1: HIGH （大きい）                |
				| 2: EQUAL（等しい)                 |
				| 3: LOW  （小さい）                |
				-------------------------------------
				""");

		System.out.print("予想する数字を入力してください->");

		for (boolean x = false; x == false;) {

			if (scanner.hasNextInt()) {
				value = scanner.nextInt();

				if (value > 0 && value <= 3) {
					x = true;
				} else {
					System.out.print("正しい値を入力してください->");
				}
			} else {
				scanner.next();
				System.out.print("正しい値を入力してください->");
			}

		}

		for (Expectation e : Expectation.values()) {
			if (e.expectVal() == value) {
				expectation = e;
				break;
			}
		}
		return expectation;

	}

	/**
	 * 続けてゲームをするかどうか
	 * @return 続けてゲームをする場合true、それ以外はfalseを返す
	 */
	private static boolean isContinue() {
		Scanner scanner = new Scanner(System.in);

		System.out.println("""
				-----------------------
				| ゲームを続けますか？|
				-----------------------
				| 1: ゲームを続ける   |
				| 2: ゲームをやめる   |
				-----------------------
				""");
		System.out.print("->");

		while (true) {
			String value = scanner.nextLine();

			if (value.equals("1")) {
				System.out.println("ゲームを続けます\n");
				return true;
			} else if (value.equals("2")) {
				return false;
			} else {
				System.out.print("正しい入力をお願いします->");
			}

		}
	}

	/**
	 * ゲームの終了を表示し、処理を終了する
	 */
	public static void finish() {

		System.out.println("お疲れさまでした。");
		System.out.println("本日は " + winCount + "回 勝利することができました。");

	}

	/**
	 * ゲームの進行を行う
	 * @return 勝利時はこのカードを、敗北時はnullを返す
	 */
	private static Card play(Card parentCard, String path) {
		//ディーラークラスに親のカードを引かせる
		if (parentCard == null) {
			System.out.print("親が");
			parentCard = Dealer.draw(deck);
		} else {
			System.out.println(
					"次の親のカードです。\n" +
							"-------------\n" +
							"| " + parentCard.getSuit() + " | " + parentCard.getDisplayValue() + " |\n" +
							"-------------\n");
		}

		//プレイヤーの入力を促す
		expectation = playerScanner();

		System.out.println("あなたの予想は " + expectation + " ですね");
		System.out.println();

		//ディーラークラスに子のカードを引かせる
		System.out.print("子が");
		Card childCard = Dealer.draw(deck);

		Expectation result = Dealer.comparison(parentCard, childCard);

		if (expectation.equals(result)) {
			record(path, parentCard, childCard, "勝ち");
			winCount++;
			System.out.println("""

					｜-----------------------------------|
					｜すばらしい！あなたの勝ちです ＾_＾ |
					｜-----------------------------------|

					""");
			System.out.println("現在の勝ち数 -> " + winCount + "\n");
			return childCard;
		} else {
			record(path, parentCard, childCard, "負け");
			System.out.println("""

					｜---------------------------|
					｜残念。。。あなたの負けです |
					｜---------------------------|

					""");
			System.out.println("現在の勝ち数 -> " + winCount + "\n");
			return null;
		}

	}

	/**
	 * ゲームで使う山札を用意する。
	 */
	private static void init() {
		//シャッフル元となるカードを準備する
		List<Card> cards = new ArrayList();

		for (Suit suit : Card.Suit.values()) {
			for (int i = 1; i <= 13; i++) {
				cards.add(new Card(suit, i));
			}

		}
		//カードをシャッフルする
		//ランダムに１枚取り出す
		//取りだしたカードを元のリストから取り除く
		while (cards.size() > 0) {
			int index = ThreadLocalRandom.current().nextInt(cards.size());
			deck.add(cards.get(index));
			cards.remove(index);
		}

	}

}
