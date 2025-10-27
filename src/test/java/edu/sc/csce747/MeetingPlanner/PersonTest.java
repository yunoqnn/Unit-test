package edu.sc.csce747.MeetingPlanner;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class PersonTest {
    private Person person;
    
    @Before
    public void setUp() {
        person = new Person("John");
    }
    
    @Test
    public void testGetName() {
        assertEquals("John", person.getName());
    }
    
    @Test
    public void testAddMeeting() throws Exception {
        Meeting meeting = new Meeting();
        meeting.setMonth(5);
        meeting.setDay(15);
        meeting.setStartTime(900);
        meeting.setEndTime(1000);
        person.addMeeting(meeting);
        assertNotNull(person.getMeeting(5, 15, 0));
    }
    
    @Test
    public void testIsBusy() throws Exception {
        Meeting meeting = new Meeting();
        meeting.setMonth(5);
        meeting.setDay(15);
        meeting.setStartTime(900);
        meeting.setEndTime(1000);
        person.addMeeting(meeting);
        assertTrue(person.isBusy(5, 15, 930, 950));
    }
}