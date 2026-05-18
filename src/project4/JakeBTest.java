package project4;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JakeBTest {
	
	ProviderTerminal provTerm;
	
	
	@Test
	void testSuspendMemberStatus() {
		provTerm = new ProviderTerminal();
	    Member suspendedMemberTest = new Member("Joe", "Suspended", 1234, "Fake Blvd.", "New York City", "NY", 11985, 222222222, true);
	    MembershipRecords.addMemList(suspendedMemberTest);
		Boolean test = false;
		Boolean result = provTerm.verifyMember(222222222);
		assertEquals(result, test);
	}
	
	@Test
	void testActiveMemberStatus() {
		provTerm = new ProviderTerminal();
		Member activeMemberTest = new Member("Joe", "Active", 1234, "Fake Rd.", "Orlando", "FL", 35548, 111111111, false);
		MembershipRecords.addMemList(activeMemberTest);
		Boolean test = true;
		Boolean result = provTerm.verifyMember(111111111);
		assertEquals(result, test);
	}
	
	@Test
	void testProviderFee() {
	    Provider providerTest = new Provider("Joe", "Tester", 1234, "Fake St.", "Chicago", "IL", 60007, 123456789);
	    MembershipRecords.addProvList(providerTest);
	    ServiceRecord serviceRecord = new ServiceRecord("12-12-1212", 123456789, 111111111, 440668, "NA");
		MembershipRecords.findProvider(123456789).getServiceRecordsForWeek().add(serviceRecord);
		assertEquals(MembershipRecords.findProvider(123456789).getFeeForWeek(), 100);
	}
	
	
	
	
	

}
