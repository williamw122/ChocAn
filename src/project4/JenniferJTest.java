package project4;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JenniferJTest {
	
	//ManagerTerminal Test
	private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final ByteArrayInputStream inputStream = new ByteArrayInputStream("".getBytes());

    private ManagerTerminal managerTerminal;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outputStream));
        System.setIn(inputStream);
        managerTerminal = new ManagerTerminal();
        providerTerminal = new ProviderTerminal();
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(System.out);
        System.setIn(System.in);
    }

    @Test
    public void testRequestReportsSummaryReport() {
        // Mock user input to test the Summary Report functionality
        System.setIn(new ByteArrayInputStream("S\n".getBytes()));
        managerTerminal.requestReports();
        String expectedOutput = "Enter S/M/P for the Summary Report, a Member Report, or a Provider Report\n" +
                "Summary Report successfully generated.\n";
        assertEquals(expectedOutput, outputStream.toString());
    }
    
    
    //ProviderTerminal Test
	private ProviderTerminal providerTerminal;
	public Member activeMemberTest;
	public Member suspendedMemberTest;

	@Test
	 void testVerifyMemberValid() {
		
		activeMemberTest = new Member("John", "Smith", 456, "Elm St.", "Austin", "TX", 35943, 88888888, false);
		MembershipRecords.addMemList(activeMemberTest);
		providerTerminal.verifyMember(88888888);
		assertEquals("Validated\n", outputStream.toString());
	}
	
	@Test
    public void testVerifyMemberInvalid() {
		
        providerTerminal = new ProviderTerminal();
        providerTerminal.verifyMember(999999999); // works
        assertEquals("Invalid\n", outputStream.toString());
    }
	
	//ProviderReportGenerator test

		@Test
		void testGetServiceFee() {
			assertEquals(ProviderDirectory.findService(123456).getFee(), 10.00f);
		}

}
