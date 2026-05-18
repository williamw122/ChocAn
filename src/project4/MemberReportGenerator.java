// author: William Woodall

package project4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MemberReportGenerator {

    public static void generateReport(Member member) {
        try {
            String fileName = member.getFirstName() + member.getLastName() + member.getMemberCard().getMemberNum() + ".txt";
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            
            // Write member information
            writer.write("Name: " + member.getFirstName() + " " + member.getLastName());
            writer.newLine();
            writer.write("Member Number: " + String.valueOf(member.getMemberCard().getMemberNum()));
            writer.newLine();
            writer.write("Street Address: " + member.getStreetNum() + " " + member.getStreetName());
            writer.newLine();
            writer.write("City: " + member.getCity());
            writer.newLine();
            writer.write("State: " + member.getState());
            writer.newLine();
            writer.write("ZIP: " + String.valueOf(member.getZip()));
            writer.newLine();
            writer.write("Services Received:");
            writer.newLine();

            // Write service records
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");

            for (ServiceRecord serviceRecord : member.getServiceRecordsForWeek()) {
                writer.write("Date of Service: " + LocalDate.parse(serviceRecord.getDateServiceProvided(), formatter));
                writer.newLine();

                // Find provider information
                Provider provider = MembershipRecords.findProvider(serviceRecord.getProviderNum());
                if (provider != null) {
                    writer.write("Provider: " + provider.getFirstName() + " " + provider.getLastName());
                    writer.newLine();
                }

                // Find service information
                Service service = ProviderDirectory.findService(serviceRecord.getServiceCode());
                if (service != null) {
                    writer.write("Service: " + service.getName());
                    writer.newLine();
                }

                writer.newLine(); // Add a blank line between service records
            }

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
