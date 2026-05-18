//author: JenniferJordan

package project4;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.*;
@SuppressWarnings("unused")

public class ManagerTerminal extends Terminal{ //class for Managers actions
	
	public static void main(String[] args) {
		new ManagerTerminal().start();
	}
	
	public void start() {
		ManagerTerminal menu = new ManagerTerminal();
		System.out.println("Enter your Manager Number to login."); //prompts user for their login number
		int managerNumber = menu.readInt();
		
		if(VerificationController.verifyManager(managerNumber)){ //verifies number is valid and belongs to a manager
			System.out.println("Manager Login Successful");
		} else {
			System.out.println("Unable to Login to Manager Terminal");
			return;
		}
		while(true) { //if login is successful has access to manager actions
			//use case: requestReports
			boolean reportsRequested = false;
			boolean weeklyAccountingProcedureRequested = false;
			//allows user to choose which action to perform by typing R or W
			System.out.println("Enter R/W to request a report or to run the Weekly Accounting Procedure.");
			String task = menu.readString();
			
			if (task.equals("R")) {
				reportsRequested = true;
			}
			if (task.equals("W")) {
				weeklyAccountingProcedureRequested = true;
			}
			if(reportsRequested) {
				menu.requestReports();
			}
			if(weeklyAccountingProcedureRequested) {
				menu.runWeeklyAccountingProcedure();
			}
			
			reportsRequested = false;
			weeklyAccountingProcedureRequested = false;
			
			//after performing action or typing invalid character asks user if they what to stay in terminal
			
			System.out.println("Would you like to stay in the manager terminal? (Y/N)");
			String option = menu.readString();
			if (option.equals("N")) {
				System.out.println("Returning to Terminal Selection Screen.");
				return;
			}
		}
	}
	//request reports
	public void requestReports() {
		System.out.println("Enter S/M/P for the Summary Report, a Member Report, or a Provider Report");
		String reportSelection = readString();
		
		//asks user which report they want
		
		if (reportSelection.equals("S")) {
			SummaryReportGenerator.generateReport();
			System.out.println("Summary Report successfully generated.");
		}
		
		else if (reportSelection.equals("M")) {
			System.out.println("Enter the Member Number of the Member Report you would like.");
		int memberNumber = readInt();
		Member member = MembershipRecords.findMember(memberNumber);
		if (member != null)
		{
			MemberReportGenerator.generateReport(member);
			System.out.println("Member Report Successfully Generated");
		} else {
			System.out.println("Your entered Member Number is invalid.");
		}
		}
		//if report is provider report prompts user for provider number
		
		else if (reportSelection.equals("P")) {
			System.out.println("Enter the Provider Number of the Provider Report you would like.");
		int providerNumber = readInt();
		Provider provider = MembershipRecords.findProvider(providerNumber);
		if (provider != null)
		{
			ProviderReportGenerator.generateReport(provider);
			System.out.println("Provider Report Successfully Generated");
		} else {
			System.out.println("Your entered Provider Number is invalid.");
		}
		}
		
		else {
			System.out.println("You have entered an invalid selection.");	
		}

	}
	
	//weekly accounting procedure
	
	public void runWeeklyAccountingProcedure() {
		WeeklyAccountingProcedure.runWeeklyAccountingProcedure();
		System.out.println("Weekly Accounting Procedure ran successfully.");
		System.out.println("Would you like to reset Service Records for the week? (Y/N)");
		String choice = readString();
		if (choice.equals("Y")) {
			for (Member member : MembershipRecords.getMemList()) {
				member.getServiceRecordsForWeek().clear();
			}
			for (Provider provider : MembershipRecords.getProvList()) {
				provider.getServiceRecordsForWeek().clear();
			}
			System.out.println("Weekly Service Records Successfully Cleared");
		}
	}

}
