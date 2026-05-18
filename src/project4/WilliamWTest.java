package project4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class WilliamWTest {

	// Generate provider report test

	@Test
	void testGetServiceFee() {
		assertEquals(ProviderDirectory.findService(598470).getFee(), 20.00f);
	}

	@Test
	void testGetServiceName() {
		assertEquals(ProviderDirectory.findService(598470).getName(), "Dietitian Session");
	}
	
	@Test
	void testFindMember() {
		Member member = new Member("John", "Smith", 456, "Elm St.", "Austin", "TX", 35943, 88888888, false);
		MembershipRecords.addMemList(member);
		assertEquals(MembershipRecords.findMember(88888888), member);
	}
	

}
