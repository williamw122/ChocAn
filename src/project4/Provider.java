// author: William Woodall

package project4;

public class Provider extends Person{
	private int providerNum;
	private float feeForWeek;

	public Provider(String firstName, String lastName, int streetNum, String streetName, String city, String state, int zip, int providerNum) {
		super(firstName, lastName, streetNum, streetName, city, state, zip);
		this.providerNum = providerNum;
		this.feeForWeek = 0.00f;
	}
	
	public int getProviderNum() {
		return providerNum;
	}
	public void setProviderNum(int provNum) {
		this.providerNum = provNum;
	}
	public int getNumConsultationsForWeek() {
        return getServiceRecordsForWeek().size();
    }

    public float getFeeForWeek() {
    	// loop through all the provider's service records to add up to the the total fee and return it
    	for (ServiceRecord serviceRecord : this.getServiceRecordsForWeek()) {
            int serviceCode = serviceRecord.getServiceCode();
            Service service = ProviderDirectory.findService(serviceCode);

            if (service != null) {
                feeForWeek += service.getFee();
            }
        }
    	return feeForWeek;
    }

}
