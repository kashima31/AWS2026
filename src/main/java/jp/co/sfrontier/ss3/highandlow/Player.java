package jp.co.sfrontier.ss3.highandlow;

/**
* プレイヤーが入力した予想を保持する。<br>
*/
public class Player {
	/**
	 * プレイヤーの予想を管理する列挙型<br>
	 * 
	*/
	public enum Expectation {
		HIGH(1), EQUAL(2), LOW(3),
		;

		private int expectVal;

		private Expectation(int expectVal) {
			this.expectVal = expectVal;
		}

		public int expectVal() {
			return expectVal;
		}

	}

	private Expectation expectation;

	public Player(Expectation expectation) {
		super();
		this.expectation = expectation;

	}

	public Expectation getExpectation() {
		return expectation;
	}

	public void setExpectation(Expectation expectation) {
		this.expectation = expectation;
	}

}
