//author: JenniferJordan

package project4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.FileReader;
import java.io.FileNotFoundException;
@SuppressWarnings("unused")

public class ProviderTerminal extends Terminal{
	
	public static void main(String[] args) {
        new ProviderTerminal().start();
	}
	
	public static int providerNumber;
	
	public void start() {
		ProviderTerminal menu = new ProviderTerminal();
		System.out.println("Enter your Provider Number to login.");
		int enteredProviderNumber = menu.readInt();
		
		if(VerificationController.verifyProvider(enteredProviderNumber)){ //using verificationConroller to verify Number entered is valid Provider Number
			System.out.println("Provider Login Successful");
		} else {
			System.out.println("Unable to Login to Provider Terminal");
			return;
		}
		providerNumber = enteredProviderNumber;
		// second use cases: request directory, bill chocAn
		boolean verifyMemberRequested = false;
		boolean directoryRequested = false;
		boolean billingRequested = false;
		while(true) {
			System.out.println("Enter a code (V/D/B) to verify a member, request the provider directory, or bill ChocAn, respectively.");
			String task = menu.readString();
			if (task.equals("V")) {
				verifyMemberRequested = true;
			}
			if (task.equals("D")) {
				directoryRequested = true;
			}
			if (task.equals("B")) {
				billingRequested = true;
			}
			if(verifyMemberRequested) {
				System.out.println("Please enter the card's Member Number.");
				int memberNumberV = menu.readInt();
				menu.verifyMember(memberNumberV);
			}
			if(directoryRequested) {
				menu.requestDirectory();
			}
			if(billingRequested) {
				System.out.println("Please enter the card's Member Number.");
				int memberNumberB = menu.readInt();
				menu.bill(memberNumberB);	
			}
			verifyMemberRequested = false;
			directoryRequested = false;
			billingRequested = false;
			System.out.println("Would you like to stay in the provider terminal? (Y/N)");
			String option = menu.readString();
			if (option.equals("N")) {
				System.out.println("Returning to Terminal Selection Screen.");
				return;
			}
		}
	}
	
	public boolean verifyMember(int memberNumber) {
		if(VerificationController.verifyMember(memberNumber)) {
			if (MembershipRecords.findMember(memberNumber).getMemberCard().getMemberStatus() == true) {
				System.out.println("Member Suspended");
				return false;
			}
			System.out.println("Validated");
			return true;
		} else {
			System.out.println("Invalid");
			return false;
		}
	}
	
	public boolean requestDirectory() {
		System.out.println("Printing Directory...");
		//test
		String line;
		try
		{
			
			BufferedReader filebufferreader = new BufferedReader(new FileReader("ProviderDirectory.txt")); //reads file
			while ((line = filebufferreader.readLine()) != null) {
				System.out.println(line);
			}
			filebufferreader.close();
			return true;
		}
		catch (FileNotFoundException fe)
		{
			System.out.println("File could not be found");
		}
		catch (IOException ie) {
			ie.printStackTrace();
		}
		return false;
	}
	
	public boolean bill(int memberNumber) {
		ProviderTerminal menu = new ProviderTerminal();
		
		if (VerificationController.verifyMember(memberNumber)) { //if member Num was verified generatesService report
			// check if the member is suspended
			if (MembershipRecords.findMember(memberNumber).getMemberCard().getMemberStatus() == true) {
				System.out.println("Member Suspended");
				return false;
			}
			Terminal reader = new Terminal();
			System.out.println("Validated");
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
			System.out.println("Please key in the date the service was provided in MM-DD-YYYY format.");
			String date = reader.readString();
			String formattedDate = null;
			try {
	            // Parse the user input into a LocalDate object and then as a string
	            formattedDate = LocalDate.parse(date, formatter).format(formatter);
	        } catch (Exception e) {
	            // Handle parsing errors
	            System.out.println("Invalid date format. Please key in the date the service was provided in MM-DD-YYYY format.");
	        }
	        if (formattedDate == null) {
	            // Handle the case where date parsing failed
	            return false;
	        }
			
			System.out.println("Do you need Provider Directory to look up service code? (Y/N) ");
			String reply = reader.readString();
			if (reply.equals("Y")) {
				ProviderTerminal d = new ProviderTerminal();
				d.requestDirectory();
			}
			System.out.println("Please enter the service code.");
			int serviceCode = reader.readInt();
			if(ProviderDirectory.findService(serviceCode) == null) {
				System.out.println("The service code entered did not correspond to any services in the provider directory.");
				return false;
			}
			System.out.println("The service code entered corresponds to: " + ProviderDirectory.findService(serviceCode).getName());
			System.out.println("Is this the service that was provided? (Y/N)");
			String yesNo = reader.readString();
			if (yesNo.equals("N")) {
				System.out.println("Returning");
				return false;
			}
			System.out.println("Enter any comments.");
			String comments = reader.readString();

		    ServiceRecord serviceRecord = new ServiceRecord(formattedDate, providerNumber, memberNumber, serviceCode, comments);
		    // add this ServiceRecord to the member and provider's array list of ServiceRecords
			MembershipRecords.findMember(memberNumber).getServiceRecordsForWeek().add(serviceRecord);
			MembershipRecords.findProvider(providerNumber).getServiceRecordsForWeek().add(serviceRecord);
			System.out.println("ChocAn Billed Successfully");
		    return true;
		}
		System.out.println("You have entered an invalid Member Number.");
		return false;
	}
}
