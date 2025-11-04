package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.MyTimer;

// based on JsonSerializationDemo
public class TestJson {
    protected void checkTimer(int initialTime, String name, MyTimer timer) {
        assertEquals(name, timer.getName());
        assertEquals(initialTime, timer.getInitialTime());
    }
}
