// author: William Woodall

package project4;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ServiceRecord {

	private String dateTimeRecorded;
	private String dateServiceProvided;
	private int providerNum;
	private int memberNum;
	private int serviceCode;
	private String comments;
	
	public ServiceRecord(String dateServiceProvided, int providerNum, int memberNum, int serviceCode, String comments) {
		// get and format the dateTimeRecorded into into MM-dd-yyyy HH:mm:ss
		LocalDateTime dateTimeRecorded = LocalDateTime.now();
		DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
		this.dateTimeRecorded = dateTimeRecorded.format(dateTimeFormatter);
		// dateServiceProvided already formatted when entered
		this.dateServiceProvided = dateServiceProvided;

		this.providerNum = providerNum;
		this.memberNum = memberNum;
		this.serviceCode = serviceCode;
		this.comments = comments;
		}
	
		public String getDateTimeRecorded() {
			return dateTimeRecorded;
		}
		public String getDateServiceProvided() {
	        return dateServiceProvided;
	    }

	    public int getProviderNum() {
	        return providerNum;
	    }

	    public int getMemberNum() {
	        return memberNum;
	    }

	    public int getServiceCode() {
	        return serviceCode;
	    }

	    public String getComments() {
	        return comments;
	    }

}
