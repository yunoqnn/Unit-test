package edu.sc.csce747.MeetingPlanner;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class OrganizationTest {
    private Organization org;
    
    @Before
    public void setUp() {
        org = new Organization();
    }
    
    @Test
    public void testOrganizationExists() {
        // Test that organization object was created
        assertNotNull(org);
    }
    
    @Test
    public void testGetEmployees() {
        // Test getting employees list
        assertNotNull(org.getEmployees());
    }
    
    @Test
    public void testGetRooms() {
        // Test getting rooms list
        assertNotNull(org.getRooms());
    }
    
    @Test
    public void testEmployeeListSize() {
        // Test that employee list has a size (even if 0)
        int size = org.getEmployees().size();
        assertTrue(size >= 0);
    }
}