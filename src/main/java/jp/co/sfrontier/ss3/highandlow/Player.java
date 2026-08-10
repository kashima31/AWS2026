package jp.co.sfrontier.ss3.highandlow;

/**
 * プレイヤーは予測をする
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
