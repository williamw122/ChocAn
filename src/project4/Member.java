// author: William Woodall

package project4;

public class Member extends Person {
	private MemberCard memberCard;
	
    public Member(String firstName, String lastName, int streetNum, String streetName, String city, String state, int zip, int memid, boolean memberSuspended) {
        super(firstName, lastName, streetNum, streetName, city, state, zip);
        // create a member card for this member
        this.memberCard = new MemberCard(this, memid, memberSuspended);
    }
    
    public MemberCard getMemberCard() {
        return memberCard;
    }
    
    
    
}
