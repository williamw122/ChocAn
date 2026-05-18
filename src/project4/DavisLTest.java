package project4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DavisLTest {
    Member testMem;
    Provider testProv;
    Member emptyMem;
    Provider emptyProv;

    @BeforeEach
	void setUp() throws Exception {
        testMem = new Member("test", "test", 1234, "test street", "test city", "test state", 11111, 123456789, false);
        testProv = new Provider("test", "test", 1234, "test street", "test city", "test state", 11111, 123456789);
	}

	@Test
	void testAddMemListValid() {
        MembershipRecords.addMemList(testMem);
        assertEquals(MembershipRecords.findMember(testMem.getMemberCard().getMemberNum()), testMem);
	}
    @Test
    void testAddMemListInvalid() {
        Member nullMem = MembershipRecords.addMemList(emptyMem);
        assertEquals(nullMem, null);
    }

	@Test
	void testAddProvListValid() {
		MembershipRecords.addProvList(testProv);
        assertEquals(MembershipRecords.findProvider(testProv.getProviderNum()), testProv);
	}
    @Test
    void testAddProvListInvalid(){
        Provider nullProv = MembershipRecords.addProvList(emptyProv);
        assertEquals(nullProv, null);
    }
    
    @Test
    void testFindServiceValid(){
        assertEquals(ProviderDirectory.findService(123456).getName(), "General Check-Up");
    }
    @Test 
    void testGetManagerNameInvalid(){
        assertEquals(ProviderDirectory.findService(111111), null);
    }
    
}

