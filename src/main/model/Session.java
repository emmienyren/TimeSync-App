package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import model.log.Event;
import model.log.EventLog;
import persistence.Writable;

// represents a session of successive timers
public class Session implements Writable {
    private List<MyTimer> timers;

    // EFFECTS: creates a new session with no timers added
    public Session() {
        timers = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a timer to the session
    public void addTimer(MyTimer t) {
        timers.add(t);
        EventLog.getInstance().logEvent(new Event("Timer (" + t.getName() + ") added to session."));
    }

    // MODIFIES: this
    // EFFECTS: removes the timer if found in list and returns true, else returns
    // false
    public boolean removeTimer(MyTimer t) {
        if (timers.contains(t)) {
            timers.remove(t);
            EventLog.getInstance().logEvent(new Event("Timer (" + t.getName() + ") removed from session."));
            return true;
        } else {
            return false;
        }
    }

    // EFFECTS: returns total time in session
    public int totalTime() {
        int total = 0;
        for (MyTimer t : timers) {
            total = total + t.getInitialTime();
        }
        return total;
    }

    // MODIFIES: this
    // EFFECTS: removes all timers from session
    public void clearAllTimers() {
        timers.clear();
        EventLog.getInstance().logEvent(new Event("All timers cleared from session."));
    }

    public List<MyTimer> getTimers() {
        return timers;
    }

    public int getNumTimers() {
        return timers.size();
    }

    // ------------------ JSON Methods ---------------------
    // modelled off of the JsonSerializationDemo
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("timers", timersToJson());
        return json;
    }

    // EFFECTS: returns timers in workroom as a JSON array
    private JSONArray timersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (MyTimer t : timers) {
            jsonArray.put(t.toJson());
        }

        return jsonArray;
    }
}
