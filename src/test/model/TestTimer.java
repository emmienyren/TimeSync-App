package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTimer {

    MyTimer timer;
    MyTimer timer2;

    @BeforeEach
    void runBefore() {
        timer = new MyTimer(60, "test");
        timer2 = new MyTimer(3, "test2");
    }

    @Test
    void testConstructor() {
        assertEquals(60, timer.getInitialTime());
        assertEquals(60, timer.getTimeLeft());
        assertTrue(timer.getPause());
        assertEquals("test", timer.getName());
        assertFalse(timer.getDone());
    }

    @Test
    void testUpdateTimerNotPaused() {
        timer.startTimer();
        timer.updateTimer();
        assertEquals(59, timer.getTimeLeft());
    }

    @Test
    void testUpdateTimerBefore() {
        assertEquals(3, timer2.getTimeLeft());
        assertFalse(timer2.getDone());
        timer2.startTimer();
        timer2.updateTimer();
        assertEquals(2, timer2.getTimeLeft());
        assertFalse(timer2.getDone());
        assertFalse(timer2.getPause());
    }

    @Test
    void testUpdateTimerAt() {
        assertEquals(3, timer2.getTimeLeft());
        assertFalse(timer2.getDone());
        timer2.startTimer();
        timer2.updateTimer();
        timer2.updateTimer();
        assertEquals(1, timer2.getTimeLeft());
        assertFalse(timer2.getDone());
        assertFalse(timer2.getPause());
    }

    @Test
    void testUpdateTimerPasses() {
        assertEquals(3, timer2.getTimeLeft());
        assertFalse(timer2.getDone());
        timer2.startTimer();
        timer2.updateTimer();
        timer2.updateTimer();
        timer2.updateTimer();
        assertEquals(1, timer2.getTimeLeft());
        assertTrue(timer2.getDone());
        assertTrue(timer2.getPause());
    }

    @Test
    void testUpdateTimerPaused() {
        timer.pauseTimer();
        assertEquals(60, timer.getTimeLeft());
        timer.updateTimer();
        assertEquals(60, timer.getTimeLeft());
        assertFalse(timer2.getDone());
    }

    @Test
    void testStartTimerAlreadyStarted() {
        timer.startTimer();
        assertFalse(timer.getPause());
    }

    @Test
    void testStartTimerPaused() {
        timer.pauseTimer();
        assertTrue(timer.getPause());
        timer.startTimer();
        assertFalse(timer.getPause());
    }

    @Test
    void testPauseTimerAlreadyStarted() {
        timer.startTimer();
        assertFalse(timer.getPause());
        timer.pauseTimer();
        assertTrue(timer.getPause());
    }

    @Test
    void testPauseTimerPaused() {
        timer.pauseTimer();
        assertTrue(timer.getPause());
        timer.pauseTimer();
        assertTrue(timer.getPause());
    }

    @Test
    void testResetTimerNotUpdated() {
        assertEquals(60, timer.getTimeLeft());
        timer.resetTimer();
        assertEquals(60, timer.getTimeLeft());
        assertFalse(timer.getDone());
    }

    @Test
    void testResetTimerUpdated() {
        timer.startTimer();
        timer.setTimeLeft(1);
        assertEquals(1, timer.getTimeLeft());
        timer.resetTimer();
        assertEquals(60, timer.getTimeLeft());
        assertFalse(timer.getDone());
    }

    @Test
    void testSetName() {
        timer.setName("new name");
        assertEquals("new name", timer.getName());
    }

    @Test
    void testSetInitialTime() {
        timer.setInitialTime(30);
        assertEquals(30, timer.getInitialTime());
    }
}
