/*
 * @author JakeBennett
 */
package project4;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.*;
import java.util.Scanner;
@SuppressWarnings("unused")
/*
 * This is the class used to verify the existence
 * of different users in the system, and is used
 * by all terminals and many methods.
 */
public class VerificationController {
	/*
	 * the following verify methods check MemberShip records
	 * for users of the type named in the method.
	 * @param memberNumber the integer to represent a member
	 * in membership records.
	 */
	public static boolean verifyMember(int memberNumber) {
		if (MembershipRecords.findMember(memberNumber)!= null) {
			return true;
		}
		return false;
	}
	/*
	 * @param providerNumber the integer to represent a
	 * provider in membership records.
	 */
	
	public static boolean verifyProvider(int providerNumber) {
		if (MembershipRecords.findProvider(providerNumber)!= null) {
			return true;
		}
		return false;
	}
	/*
	 * @param mangerNumber the integer to represent a
	 * manager in membership records.
	 */
	public static boolean verifyManager(int managerNumber) {
		if (MembershipRecords.getManager().getManagerNum() == managerNumber)
		{
			return true;
		}
		return false;
	}
	/*
	 * @param operatorNumber the integer to represent a
	 * operator in membership records.
	 */
	public static boolean verifyOperator(int operatorNumber) {
		if (MembershipRecords.getOperator().getOperatorNum() == operatorNumber)
		{
			return true;
		}
		return false;
	}
	/*
	 * @param num the integer to represent a
	 * member card.
	 */
	public static boolean scan(int num) {
		String line;
		int searchCode = 0;
		try
		{
			//BufferedReader filebufferreader = new BufferedReader(new FileReader("C:\\Users\\jakem\\eclipse-workspace\\p4\\src\\p4\\MembershipRecords.txt"));
			BufferedReader filebufferreader = new BufferedReader(new FileReader("MembershipRecords copy.txt")); //reads file

			while ((line = filebufferreader.readLine()) != null) {
				// System.out.println(line);
				try 
				{
					searchCode = Integer.parseInt(line);
				}
				catch (NumberFormatException nfe)
				{
					// nothing needs to go here
				}
				if(searchCode==num) {
					
					line = filebufferreader.readLine();
					if (line.equals("Suspended Member")) {
						System.out.println("Member Suspended");
						filebufferreader.close();
						return false;
					}
					line = filebufferreader.readLine();
					System.out.println("Validated");
					System.out.println("Name: " + line);
					filebufferreader.close();
					return true;
				}
			}
			filebufferreader.close();
			System.out.println("Invalid Number");
			return false;
		}
		catch (FileNotFoundException fe)
		{
			System.out.println("Membership Records could not be found");
			return false;
		}
		catch (IOException ie) {
			ie.printStackTrace();
			return false;
		}
	}
	/*
	 * Method to check for a service record
	 * @param num the integer to represent a
	 * service record in the database.
	 */
	public static boolean check(int num) {
		String line;
		int searchCode = 0;
		
		try
		{
			BufferedReader filebufferreader = new BufferedReader(new FileReader("ProviderDirectory.txt"));
			
			while((line = filebufferreader.readLine()) != null) {
				
				try
				{
					searchCode = Integer.parseInt(line);
					//System.out.println(searchCode);
				}
				catch (NumberFormatException nfe)
				{
					//leave empty
				}
				if (searchCode == num) {
					line = filebufferreader.readLine();
					System.out.println("Service: " + line);
					filebufferreader.close();
					return true;
				}
			}
			filebufferreader.close();
			System.out.println("Invalid Number");
			return false;
		}
		catch(FileNotFoundException fe)
		{
			System.out.println("Provider Directory could not be found");
			return false;
		}
		catch (IOException ie) {
			ie.printStackTrace();
			return false;
		}
	}
}
