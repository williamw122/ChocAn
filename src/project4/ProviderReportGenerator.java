// author: William Woodall
package project4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * This class generates a report for a given provider and writes it to a text file.
 */
public class ProviderReportGenerator {

    /**
     * Generates a report for the given provider and writes it to a text file.
     *
     * @param provider The provider for whom the report is generated.
     */
    public static void generateReport(Provider provider) {
        try {
            // Create a file name based on provider information
            String fileName = provider.getFirstName() + provider.getLastName() + provider.getProviderNum() + ".txt";
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

            // Write provider information to the file
            writer.write("Name: " + provider.getFirstName() + " " + provider.getLastName());
            writer.newLine();
            writer.write("Provider Number: " + String.valueOf(provider.getProviderNum()));
            writer.newLine();
            writer.write("Street Address: " + String.valueOf(provider.getStreetNum()) + " " + provider.getStreetName());
            writer.newLine();
            writer.write("City: " + provider.getCity());
            writer.newLine();
            writer.write("State: " + provider.getState());
            writer.newLine();
            writer.write("ZIP: " + String.valueOf(provider.getZip()));
            writer.newLine();

            // If provider has consultations, write their service records
            if (provider.getNumConsultationsForWeek() != 0) {
                writer.newLine();
                writer.write("Services Provided: ");
                writer.newLine();

                // Write service records for the week
                for (ServiceRecord serviceRecord : provider.getServiceRecordsForWeek()) {
                    writer.write("Date of Service: " + serviceRecord.getDateServiceProvided());
                    writer.newLine();
                    writer.write("Date and Time Received: " + serviceRecord.getDateTimeRecorded());
                    writer.newLine();

                    // Find member information
                    Member member = MembershipRecords.findMember(serviceRecord.getMemberNum());
                    if (member != null) {
                        writer.write("Member Name: " + member.getFirstName() + " " + member.getLastName());
                        writer.newLine();
                        writer.write("Member Number: " + String.valueOf(member.getMemberCard().getMemberNum()));
                        writer.newLine();
                    }

                    // Find service information
                    Service service = ProviderDirectory.findService(serviceRecord.getServiceCode());
                    if (service != null) {
                        writer.write("Service: " + service.getName());
                        writer.newLine();
                        writer.write("Fee: " + String.valueOf(service.getFee()));
                        writer.newLine();
                    }

                    writer.newLine(); // Add a blank line between service records
                }
            }

            // Write total consultations and fee for the week
            writer.write("Total Consultations: " + provider.getNumConsultationsForWeek());
            writer.newLine();
            writer.write("Total Fee for Week: " + provider.getFeeForWeek());
            writer.newLine();

            // Close the file writer
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}