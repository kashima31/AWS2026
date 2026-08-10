package jp.co.sfrontier.ss3.highandlow;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

import jp.co.sfrontier.ss3.highandlow.Card.Suit;

public class Kadai1 {
	
	static int count = 0;
	
	public static List<Card> trump = new ArrayList<>();
	
	private static Expectation expectation = null;
	
	public static void main(String[] args) {

		// TODO 自動生成されたメソッド・スタブ
		
		//ゲームで使用する山札を用意する
		init();
		
		Card parentCard = null;
		for(;;) {
			parentCard = play(parentCard,args[0]);
			
			if(!isContinue()) {
				break;
			}
			
		}
		
		//終了処理を行う
		finish();

	}
	
	/**
	 * プレイヤーのスコアを記録する。
	 */
	private static void record(String pas,Card perentCard,Card childCard,int result) {
		// TODO 自動生成されたメソッド・スタブ
		
		int year = LocalDateTime.now().getYear();
		int month = LocalDateTime.now().getMonthValue();
		int day = LocalDateTime.now().getDayOfMonth();
		
		try {
			FileWriter fw = new FileWriter(pas,true);
			BufferedWriter bufferfw = new BufferedWriter(fw);
			bufferfw.append(String.valueOf(year));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(month));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(day));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(perentCard.getSuit() + "," + Card.DisplayNum(perentCard)));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(childCard.getSuit() + "," + Card.DisplayNum(childCard)));
			bufferfw.append(",");
			bufferfw.append(String.valueOf(result));
			bufferfw.newLine();
			
			bufferfw.close();
		} catch (IOException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
		
	}

	/**
	 * プレイヤーの予想を入力させ、予測を返す
	 * @param expectation
	 */
	private static Expectation playerScaner(Expectation expectation) {

		// TODO 自動生成されたメソッド・スタブ
		Scanner scanner = new Scanner(System.in);
		System.out.println("次のカードは現在のカードと比べてどうなるか予想してください。");
		System.out.println("1: HIGH（大きい）");
		System.out.println("2: EQUAL（等しい）");
		System.out.println("3: LOW（小さい）");
		System.out.print("予想する数字を入力してください->");
		String value= scanner.nextLine();
		for (Expectation e : Expectation.values()) {
		    if (e.getVal() == Integer.parseInt(value)) {
		    		expectation = e;
		        break;
		    }
		}
		return expectation;
		
	}
	
	/**
	 * 続けてゲームをするかどうか
	 * @return　続けてゲームをする場合true、それ以外はfalseを返す
	 */
	private static boolean isContinue() {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("ゲームを続けますか？");
		System.out.println("1: ゲームを続ける");
		System.out.println("0: ゲームをやめる");
		System.out.print("->");
		
		while(true) {
			String value= scanner.nextLine();
			
			if(value.equals("1")) {
				System.out.println("ゲームを続けます");
				return true;
			}else if(value.equals("0")){
				return false;
			}else {
				System.out.println("正しい入力をお願いします。");
				System.out.print("->");
			}
			
		}
	}
	
	/**
	 * ゲームの終了を表示し、処理を終了する
	 * @return　子のカードを返す
	 */
	public static void finish() {
		
		System.out.println("お疲れさまでした。");
		System.out.println("本日は" + count + "回勝利することができました。");
		
	}
	
	/**
	 * ゲームの進行を行う
	 */
	private static Card play(Card parentCard,String pas) {
		//ディーラークラスに親のカードを引かせる
		if(parentCard == null) {
			parentCard = Dealer.drow(trump);
		}
				
		//プレイヤーの入力を促す
		expectation = playerScaner(expectation);
					
		System.out.println("あなたの予想は" + expectation + "ですね");
		System.out.println();
				
		//ディーラークラスに子のカードを引かせる
		Card childCard = Dealer.drow(trump);
				
		Expectation Result= Dealer.Comparison(parentCard,childCard);
				
		if(expectation.equals(Result)) {
			record(pas,parentCard,childCard,1);
			count++;
		}else {
			record(pas,parentCard,childCard,0);
		}
				
		System.out.println(count);
				
		return childCard;
	}
	
	/**
	 * ゲームで使う山札を用意する。
	 */
	private static void init() {
		//シャッフル元となるカードを準備する
		List<Card> cards = new ArrayList<Card>();
		for(Suit suit:Card.Suit.values()) {
			for(int i = 1 ; i <= 13 ; i++) {
				cards.add(new Card(suit, i));
			}
			
		}
        //カードをシャッフルする
        //ランダムに１枚取り出す
        //取りだしたカードを元のリストから取り除く
		while(cards.size() > 0){
			int index = ThreadLocalRandom.current().nextInt(cards.size());
			trump.add(cards.get(index));
			cards.remove(index);
		}
		
	}

}


