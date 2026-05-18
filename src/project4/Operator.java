// author: William Woodall

package project4;

public class Operator {
	private String operatorName;
	private int operatorNum;
	
	public Operator(String operatorName, int operatorNum) {
		this.operatorName = operatorName;
		this.operatorNum = operatorNum;
	}
	
	public String getOperatorName() {
		return operatorName;
	}
	
	public int getOperatorNum() {
		return operatorNum;
	}
}
