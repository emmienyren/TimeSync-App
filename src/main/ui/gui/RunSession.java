package ui.gui;

import java.util.List;

import model.MyTimer;
import model.Session;

// runs the session, starting and displaying all the timers in succession
public class RunSession {

    List<MyTimer> timers;

    // EFFECTS: runs each timer in session successively
    public RunSession(Session session) {
        timers = session.getTimers();
        int timeSoFar = 0;
        for (MyTimer t : timers) {
            timeSoFar = timeSoFar + t.getInitialTime();
            new TimerGUI(timeSoFar, t.getInitialTime(), t.getName());
        }
    }

}
