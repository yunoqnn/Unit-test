package edu.sc.csce747.MeetingPlanner;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class RoomTest {
    private Room room;
    
    @Before
    public void setUp() {
        room = new Room("Room101");
    }
    
    @Test
    public void testGetID() {
        assertEquals("Room101", room.getID());
    }
    
    @Test
    public void testAddMeeting() throws Exception {
        Meeting meeting = new Meeting();
        meeting.setMonth(5);
        meeting.setDay(15);
        meeting.setStartTime(900);
        meeting.setEndTime(1000);
        room.addMeeting(meeting);
        assertNotNull(room.getMeeting(5, 15, 0));
    }
    
    @Test
    public void testIsBusy() throws Exception {
        Meeting meeting = new Meeting();
        meeting.setMonth(5);
        meeting.setDay(15);
        meeting.setStartTime(900);
        meeting.setEndTime(1000);
        room.addMeeting(meeting);
        assertTrue(room.isBusy(5, 15, 930, 950));
    }
}