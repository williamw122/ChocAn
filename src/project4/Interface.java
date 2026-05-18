/*
 * The main interface class. This is the core program to use to run
 * all of the use cases/terminals.
 * @author JakeBennett
 */
package project4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Interface {
	
	/*
	 * The setup function for Interface. 
	 * Creates necessary members to be able to go through 
	 * all of the use cases. Needs no command arguments.
	 */
	public static void main(String[] args) {
	    
		// tester members and provider (there is only one manager and operator, which are already in program)
		Member activeMemberTest = new Member("Joe", "Active", 1234, "Fake Rd.", "Orlando", "FL", 35548, 111111111, false);
	    Member suspendedMemberTest = new Member("Joe", "Suspended", 1234, "Fake Blvd.", "New York City", "NY", 11985, 222222222, true);
	    Provider providerTest = new Provider("Joe", "Tester", 1234, "Fake St.", "Chicago", "IL", 60007, 123456789);
	    MembershipRecords.addMemList(activeMemberTest);
	    MembershipRecords.addMemList(suspendedMemberTest);
	    MembershipRecords.addProvList(providerTest);

		new Interface().start();
	}
	/*
	 * The terminal selection function for the interface.
	 * Allows users to go in and out of the different terminals.
	 */
	public void start() {
		while (true) {
			System.out.println("Enter a character (P/M/O) to enter its respective Terminal");
			InputStreamReader sr = new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(sr);
			String providerString = "P";
			String managerString = "M";
			String operatorString = "O";
			String terminalType = "N";
			try {
				String type = br.readLine();
				terminalType = type;
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (terminalType.equals(providerString)) {
				System.out.println("You have entered the Provider Terminal");
				new ProviderTerminal().start();
			} 
			else if(terminalType.equals(managerString)){
				System.out.println("You have entered the Manager Terminal");
				new ManagerTerminal().start();
			} 
			else if(terminalType.equals(operatorString)){
				System.out.println("You have entered the Operator Terminal");
				new OperatorTerminal().start();
			} 
			else {
				System.out.println("You have entered an incorrect chracter " + terminalType + ".");
			}
		}
	}
}
