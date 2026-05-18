// author: William Woodall

package project4;

public class Manager {
	private String managerName;
	private int managerNum;
	
	public Manager(String managerName, int managerNum) {
		this.managerName = managerName;
		this.managerNum = managerNum;
	}
	
	public String getManagerName() {
		return managerName;
	}
	
	public int getManagerNum() {
		return managerNum;
	}
}
