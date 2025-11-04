package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.Test;

import model.Session;
import model.MyTimer;

// based on JsonSerializationDemo
public class TestJsonReader extends TestJson {
    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/fakeFile.json");
        try {
            Session s = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testReaderEmptySession() {
        JsonReader reader = new JsonReader("./data/emptySession.json");
        try {
            Session s = reader.read();
            assertEquals(0, s.getNumTimers());
        } catch (IOException e) {
            fail("Exceptions should not have been thrown");
        }
    }

    @Test
    public void testReaderGeneralSession() {
        JsonReader reader = new JsonReader("./data/generalSession.json");
        try {
            Session s = reader.read();
            assertEquals(2, s.getNumTimers());
            List<MyTimer> timers = s.getTimers();
            checkTimer(10, "Study", timers.get(0));
            checkTimer(5, "Break", timers.get(1));
        } catch (IOException e) {
            fail("Exceptions should not have been thrown");
        }
    }
}
