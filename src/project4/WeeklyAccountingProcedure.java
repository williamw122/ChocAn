// author: William Woodall

package project4;

public class WeeklyAccountingProcedure {
	
	public static void runWeeklyAccountingProcedure() {
		for (Member member : MembershipRecords.getMemList()) {
			MemberReportGenerator.generateReport(member);
		}
		for (Provider provider : MembershipRecords.getProvList()) {
			ProviderReportGenerator.generateReport(provider);
		}
		SummaryReportGenerator.generateReport();
	}
}
