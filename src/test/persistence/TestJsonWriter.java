package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.Test;

import model.Session;
import model.MyTimer;

// based on JsonSerializationDemo
public class TestJsonWriter extends TestJson {

    @Test
    public void testWriterInvalidFile() {
        try {
            Session s = new Session();
            JsonWriter writer = new JsonWriter(".data/illegalFileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testWriterEmptySession() {
        try {
            Session s = new Session();
            JsonWriter writer = new JsonWriter("./data/emptySession.json");
            writer.open();
            writer.write(s);
            writer.close();

            JsonReader reader = new JsonReader("./data/emptySession.json");
            s = reader.read();
            assertEquals(0, s.getNumTimers());

        } catch (IOException e) {
            fail("Exceptions should not have been thrown");
        }
    }

    @Test
    public void testWriterGeneralSession() {
        try {
            Session s = new Session();
            MyTimer t1 = new MyTimer(10, "Study");
            MyTimer t2 = new MyTimer(5, "Break");
            s.addTimer(t1);
            s.addTimer(t2);
            JsonWriter writer = new JsonWriter("./data/generalSession.json");
            writer.open();
            writer.write(s);
            writer.close();

            JsonReader reader = new JsonReader("./data/generalSession.json");
            s = reader.read();
            List<MyTimer> timers = s.getTimers();
            checkTimer(10, "Study", timers.get(0));
            checkTimer(5, "Break", timers.get(1));

        } catch (IOException e) {
            fail("Exceptions should not have been thrown");
        }
    }

}
