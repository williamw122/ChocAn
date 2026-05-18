// author: William Woodall

package project4;

public class MemberCard {
    private int memberNum;
    private boolean memberSuspended;

    public MemberCard(Member member, int memberNum, boolean memberSuspended) {
        this.memberNum = memberNum;
        this.memberSuspended = memberSuspended;
    }

    public int getMemberNum() {
        return memberNum;
    }
    
    public void setMemberNum(int memberNum) {
    	this.memberNum = memberNum;
    }
    
    public boolean getMemberStatus() {
    	return memberSuspended;
    }
    	
    public void setMemberSuspendedTrue() {
    	this.memberSuspended = true;
    }
    
    public void setMemberSuspendedFalse() {
    	this.memberSuspended = false;
    }
    
}
