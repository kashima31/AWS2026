package jp.co.sfrontier.ss3.highandlow;

public enum Expectation{
	HIGH(1),
	EQUAL(2),
	LOW(3),
	;
	
	private int val;
	
	private Expectation(int val) {
		this.val = val;
	}

	public int getVal() {
		return val;
	}

	public void setVal(int val) {
		this.val = val;
	}
}
