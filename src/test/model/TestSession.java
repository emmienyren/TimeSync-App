package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSession {

    Session session;
    MyTimer t1;
    MyTimer t2;
    MyTimer t3;

    @BeforeEach
    void runBefore() {
        session = new Session();
        t1 = new MyTimer(60, "t1");
        t2 = new MyTimer(120, "t2");
        t3 = new MyTimer(37, "t3");
    }

    @Test
    void testConstructor() {

    }

    @Test
    void testAddTimer() {
        session.addTimer(t1);
        assertEquals(1, session.getNumTimers());
        assertEquals(t1, session.getTimers().get(0));
    }

    @Test
    void testAddTimerTwice() {
        session.addTimer(t1);
        session.addTimer(t2);

        List<MyTimer> expected = new ArrayList<>();
        expected.add(t1);
        expected.add(t2);

        assertEquals(expected, session.getTimers());
        assertEquals(2, session.getNumTimers());
        assertEquals(t1, session.getTimers().get(0));
        assertEquals(t2, session.getTimers().get(1));
    }

    @Test
    void testRemoveTimerThereFirst() {
        session.addTimer(t1);
        session.addTimer(t2);
        session.addTimer(t3);

        List<MyTimer> expected = new ArrayList<>();
        expected.add(t1);
        expected.add(t2);
        expected.add(t3);

        assertEquals(expected, session.getTimers());
        assertTrue(session.removeTimer(t1));
        expected.remove(t1);
        assertEquals(expected, session.getTimers());
    }

    @Test
    void testRemoveTimerThereMiddle() {
        session.addTimer(t1);
        session.addTimer(t2);
        session.addTimer(t3);

        List<MyTimer> expected = new ArrayList<>();
        expected.add(t1);
        expected.add(t2);
        expected.add(t3);

        assertEquals(expected, session.getTimers());
        assertTrue(session.removeTimer(t2));
        expected.remove(t2);
        assertEquals(expected, session.getTimers());
    }

    @Test
    void testRemoveTimerThereLast() {
        session.addTimer(t1);
        session.addTimer(t2);
        session.addTimer(t3);

        List<MyTimer> expected = new ArrayList<>();
        expected.add(t1);
        expected.add(t2);
        expected.add(t3);

        assertEquals(expected, session.getTimers());
        assertTrue(session.removeTimer(t3));
        expected.remove(t3);
        assertEquals(expected, session.getTimers());
    }

    @Test
    void testRemoveTimerNotThere() {
        assertFalse(session.removeTimer(t1));
    }

    @Test
    void testTotalTimeNoTimers() {
        assertEquals(0, session.totalTime());
    }

    @Test
    void testTotalTimeManyTimers() {
        session.addTimer(t1);
        session.addTimer(t2);
        session.addTimer(t3);

        int total = (t1.getInitialTime() + t2.getInitialTime() + t3.getInitialTime());

        assertEquals(total, session.totalTime());
    }

    @Test
    void testClearAllTimers() {
        session.addTimer(t1);
        session.addTimer(t2);
        session.addTimer(t3);

        List<MyTimer> expected = new ArrayList<>();
        expected.add(t1);
        expected.add(t2);
        expected.add(t3);

        assertEquals(expected, session.getTimers());
        session.clearAllTimers();
        expected.clear();
        assertEquals(expected, session.getTimers());

    }

}
