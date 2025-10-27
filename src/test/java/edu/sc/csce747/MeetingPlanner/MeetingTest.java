package edu.sc.csce747.MeetingPlanner;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class MeetingTest {
    private Meeting meeting;
    
    @Before
    public void setUp() {
        meeting = new Meeting();
    }
    
    @Test
    public void testSetMonth() {
        meeting.setMonth(5);
        assertEquals(5, meeting.getMonth());
    }
    
    @Test
    public void testSetDay() {
        meeting.setDay(15);
        assertEquals(15, meeting.getDay());
    }
    
    @Test
    public void testSetStartTime() {
        meeting.setStartTime(900);
        assertEquals(900, meeting.getStartTime());
    }
    
    @Test
    public void testSetEndTime() {
        meeting.setEndTime(1000);
        assertEquals(1000, meeting.getEndTime());
    }
}