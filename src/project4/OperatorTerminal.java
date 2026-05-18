// Author: Davis Lowry
package project4;

import java.util.List;
@SuppressWarnings("unused")

public class OperatorTerminal extends Terminal {
    public static void main(String[] args) {
        new OperatorTerminal().start();
    }
   
    public void start() {
		OperatorTerminal menu = new OperatorTerminal();
        //terminal login
		System.out.println("Enter your Operator Number to login.");
		int operatorNumber = menu.readInt();
		
		if(VerificationController.verifyOperator(operatorNumber)){
			System.out.println("Operator Login Successful");
		} else {
			System.out.println("Unable to Login to Operator Terminal");
			return;
		}
        while(true) {
        	boolean editMemRequested = false;
        	boolean addMemRequested = false;
        	boolean deleteMemRequested = false;
        	boolean editProvRequested = false;
        	boolean addProvRequested = false;
        	boolean deleteProvRequested = false;
        	//select what list you want to edit
            System.out.println("Enter P to edit providers or enter M to edit members.");
            String pM = menu.readString();
            if(pM.equals("M")){
                //select edit, add, or delete
                System.out.println("Enter E to edit a member's data, enter A to add a member to the system, or enter D to delete a member.");
                String task = menu.readString();
                if (task.equals("E")) {
                    editMemRequested = true;
                }
                if (task.equals("A")) {
                    addMemRequested = true;
                }
                if (task.equals("D")) {
                    deleteMemRequested = true;
                }
            }
            if(pM.equals("P")){
                //select edit, add, or delete
                System.out.println("Enter E to edit a provider's data, enter A to add a provider to the system, or enter D to delete a provider");
                String task = menu.readString();
                 if (task.equals("E")) {
                    editProvRequested = true;
                }
                if (task.equals("A")) {
                    addProvRequested = true;
                }
                if (task.equals("D")) {
                    deleteProvRequested = true;
                }
            }
            
            if(editMemRequested) {
            	menu.editMem();
            }
            if(addMemRequested) {
            	menu.addMem();
            }
            if(deleteMemRequested) {
            	menu.deleteMem();
            }
            if(editProvRequested) {
            	menu.deleteProv();
            }
            if(addProvRequested) {
            	menu.addProv();
            }
            if(deleteProvRequested) {
            	menu.deleteProv();
            }
            
        	editMemRequested = false;
        	addMemRequested = false;
        	deleteMemRequested = false;
        	editProvRequested = false;
        	addProvRequested = false;
        	deleteProvRequested = false;
            //Check if the user wants to keep using the operator terminal
	        System.out.println("Would you like to stay in the operator terminal? (Y/N)");
			String option = menu.readString();
			if (option.equals("N")) {
				System.out.println("Returning to Terminal Selection Screen.");
				return;
			}
        }
    }

    
     private void deleteMem() {
        OperatorTerminal menu = new OperatorTerminal();
        System.out.println("Enter 9 digit member id: ");
        //get the member id
        int memid = menu.readInt();
        //delete member with this id
        MembershipRecords.deleteMem(memid);
        System.out.println("Member Successfully Removed");
    
    }
    private void deleteProv() {
        OperatorTerminal menu = new OperatorTerminal();
        System.out.println("Enter 9 digit provider id: ");
        //get the provider id
        int provID = menu.readInt();
        //delete provider with this id
        MembershipRecords.deleteProv(provID);
        System.out.println("Member Successfully Deleted");
    }

    private void addProv() {
        OperatorTerminal menu = new OperatorTerminal();
        System.out.println("Enter Provider Info");
        //gather all the attributes for the new provider
        System.out.println("9 digit prov id: ");
        int provid = menu.readInt();
        System.out.println("first name: ");
        String firstName = menu.readString();
        System.out.println("last name: ");
        String lastName = menu.readString();
        System.out.println("street num: ");
        int streetNum = menu.readInt();
        System.out.println("street name: ");
        String streetName = menu.readString();
        System.out.println("city: ");
        String city = menu.readString();
        System.out.println("state: ");
        String state = menu.readString();
        System.out.println("zip code: ");
        int zip = menu.readInt();
        //create new provider object
        Provider newProv = new Provider(firstName, lastName, streetNum, streetName, city, state, zip, provid);
        //add provider to list
        MembershipRecords.addProvList(newProv);
        System.out.println("Provider Successfully Added");
    }

    public void addMem() {
        //get member information
        OperatorTerminal menu = new OperatorTerminal();
        System.out.println("Enter Member Info");
        System.out.println("9 digit mem id: ");
        int memid = menu.readInt();
        System.out.println("first name: ");
        String firstName = menu.readString();
        System.out.println("last name: ");
        String lastName = menu.readString();
        System.out.println("street num: ");
        int streetNum = menu.readInt();
        System.out.println("street name: ");
        String streetName = menu.readString();
        System.out.println("city: ");
        String city = menu.readString();
        System.out.println("state: ");
        String state = menu.readString();
        System.out.println("zip code: ");
        int zip = menu.readInt();
        //generator member
        Member newMem = new Member(firstName, lastName, streetNum, streetName, city, state, zip, memid, false);
        //add member to list
        MembershipRecords.addMemList(newMem);
        System.out.println("Member Successfully Added");

    }

    private void editProv() {
        OperatorTerminal menu = new OperatorTerminal();
        //get the id of the provider that needs to be edited
        System.out.println("What is the provider id of the provider you would like to edit?");
            int provID = menu.readInt();
            List<Provider> myList = MembershipRecords.getProvList();
            //find provider
            for(int i = 0; i < myList.size(); i++){
                if(myList.get(i).getProviderNum() == provID){
                    //get the attribute that the user wants to edit
                    Provider editProv = myList.get(i);
                    System.out.println("Type the name of the attribute you would like to edit? \nfirstName\nlastName\nstreetNum\nstreetName\ncity\nstate\nzip\nprovid\nstatus");
                    String editAttr = menu.readString();
                    //change the desired attribute
                    if (editAttr.equals("firstName")){
                        System.out.println("Enter new first name: ");
                        String newName = menu.readString();
                        editProv.setFirstName(newName);
                    }
                    if (editAttr.equals("lastName")){
                        System.out.println("Enter new last name:");
                        String newLName = menu.readString();
                        editProv.setLastName(newLName);
                    }
                    if (editAttr.equals("streetNum")){
                        System.out.println("Enter new streetNum");
                        int newStreetNum = menu.readInt();
                        editProv.setStreetNum(newStreetNum);
                    }
                    if (editAttr.equals("streetName")){
                        System.out.println("Enter new streetName: ");
                        String newStreetName = menu.readString();
                        editProv.setStreetName(newStreetName);
                    }
                    if (editAttr.equals("city")){
                        System.out.println("Enter new city: ");
                        String newCity = menu.readString();
                        editProv.setCity(newCity);
                    }
                    if (editAttr.equals("state")){
                        System.out.println("Enter new state: ");
                        String newState = menu.readString();
                        editProv.setState(newState);
                    }
                    if (editAttr.equals("zip")){
                    	System.out.println("Enter zip");
                        int newZip = menu.readInt();
                        editProv.setZip(newZip);
                        
                    }
                    if (editAttr.equals("provid")){
                    	System.out.println("Enter ID");
                    	int newID = menu.readInt();
                    	editProv.setProviderNum(newID);
                    }
                    System.out.println("Provider Successfully Edited");
                }
            }
    }

    private void editMem() {
        OperatorTerminal menu = new OperatorTerminal();
        //get the id of the member that the user wants to edit
        System.out.println("What is the member id of the member you would like to edit?");
            int memID = menu.readInt();
            List<Member> myList = MembershipRecords.getMemList();
            // find member
            for(int i = 0; i < myList.size(); i++){
                if(myList.get(i).getMemberCard().getMemberNum() == memID){
                    Member editMem = myList.get(i);
                    //get the attribute the user wants to edit
                    System.out.println("Type the name of the attribute you would like to edit? \nfirstName\nlastName\nstreetNum\nstreetName\ncity\nstate\nzip\nmemid\nstatus");
                    String editAttr = menu.readString();
                    //change the correct attribute
                    if (editAttr.equals("firstName")){
                        System.out.println("Enter new first name: ");
                        String newName = menu.readString();
                        editMem.setFirstName(newName);
                    }
                    if (editAttr.equals("lastName")){
                        System.out.println("Enter new last name:");
                        String newLName = menu.readString();
                        editMem.setLastName(newLName);
                    }
                    if (editAttr.equals("streetNum")){
                        System.out.println("Enter new streetNum");
                        int newStreetNum = menu.readInt();
                        editMem.setStreetNum(newStreetNum);
                    }
                    if (editAttr.equals("streetName")){
                        System.out.println("Enter new streetName: ");
                        String newStreetName = menu.readString();
                        editMem.setStreetName(newStreetName);
                    }
                    if (editAttr.equals("city")){
                        System.out.println("Enter new city: ");
                        String newCity = menu.readString();
                        editMem.setCity(newCity);
                    }
                    if (editAttr.equals("state")){
                        System.out.println("Enter new state: ");
                        String newState = menu.readString();
                        editMem.setState(newState);
                    }
                    if (editAttr.equals("zip")){
                    	System.out.println("Enter zip");
                        int newZip = menu.readInt();
                        editMem.setZip(newZip);
                        
                    }
                    if (editAttr.equals("memid")){
                    	System.out.println("Enter ID");
                    	MemberCard card = editMem.getMemberCard();
                    	int newID = menu.readInt();
                    	card.setMemberNum(newID);
                    }
                    if (editAttr.equals("status")){
                    	Boolean suspended = editMem.getMemberCard().getMemberStatus();
                    	String status;
                    	if(suspended) {
                    		status = "suspended";
                    	} else {
                    		status = "active";
                    	}
                    	System.out.println("The member's current status is " + status + ". Would you like to change it? (Y/N)");
                    	String option = menu.readString();
            			if (option.equals("Y")) {
            				if(suspended) {
            					editMem.getMemberCard().setMemberSuspendedFalse();
                        	} else {
                        		editMem.getMemberCard().setMemberSuspendedTrue();
                        	}
            			}
                    }
                }
            }
            System.out.println("Member Successfully Edited");
    }

}
