package jp.co.sfrontier.ss3.highandlow;

/**
2
* プレイヤーが入力した予想を保持する。<br>
3
*/
public class Player {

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
