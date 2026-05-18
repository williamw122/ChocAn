// author: William Woodall

package project4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SummaryReportGenerator {

    public static void generateReport() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("SummaryReport.txt"));

            writer.write("Summary Report for Providers to be Paid This Week");
            writer.newLine();
            writer.newLine();
            writer.write(String.format("%-20s%-20s%-20s", "Provider", "Consultations", "Fee"));
            writer.newLine();

            int numProvidersWhoProvided = 0;
            int totalNumConsultations = 0;
            float totalFee = 0.00f;
            
            for (Provider provider : MembershipRecords.getProvList()) {
                float feeForWeek = provider.getFeeForWeek();
                int numConsultationsForWeek = provider.getNumConsultationsForWeek();
                

                // Include providers in the report if they've had consultations this week 
                if (numConsultationsForWeek != 0) {
                	writer.write(String.format("%-20s%-20d%-20.2f",
                            provider.getFirstName() + " " + provider.getLastName(),
                            numConsultationsForWeek,
                            feeForWeek));
                    numProvidersWhoProvided += 1;
                    totalNumConsultations += numConsultationsForWeek;
                    totalFee += feeForWeek;
                	writer.newLine();
                }
            }
            
            writer.newLine();
            writer.write("Number of Providers Who Provided: " + String.valueOf(numProvidersWhoProvided));
        	writer.newLine();
            writer.write("Total Number of Consultations: " + String.valueOf(totalNumConsultations));
        	writer.newLine();
            writer.write("Total Fee: " + String.valueOf(totalFee));
        	writer.newLine();


            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
