package model;

import org.json.JSONObject;

import model.log.Event;
import model.log.EventLog;
import persistence.Writable;

// represents a timer with a name and an amount of time left in seconds
public class MyTimer implements Writable {

    private int initialTime; // time that the timer is initialized with
    private int timeLeft; // time remaining in seconds
    private String name;
    private boolean pause;
    private boolean done;

    // REQUIRES: time >= 0
    // EFFECTS: creates a new timer with an amount of time and a name
    public MyTimer(int time, String name) {
        this.initialTime = time;
        this.timeLeft = time;
        this.name = name;
        this.pause = true;
        this.done = false;
    }

    // MODIFIES: this
    // EFFECTS: if the timer isn't paused and won't hit zero, updates the timer
    public void updateTimer() {
        if (!pause) {
            if ((timeLeft - 1) > 0) {
                timeLeft--;
            } else {
                pauseTimer();
                done = true;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: starts the timer
    public void startTimer() {
        pause = false;
    }

    // MODIFIES: this
    // EFFECTS: pauses the timer
    public void pauseTimer() {
        pause = true;
    }

    // MODIFIES: this
    // EFFECTS: resets the timer to initial settings
    public void resetTimer() {
        pauseTimer();
        timeLeft = initialTime;
        done = false;
    }

    public int getInitialTime() {
        return initialTime;
    }

    public int getTimeLeft() {
        return timeLeft;
    }

    public String getName() {
        return name;
    }

    public boolean getPause() {
        return pause;
    }

    public boolean getDone() {
        return done;
    }

    public void setInitialTime(int time) {
        this.initialTime = time;
        EventLog.getInstance().logEvent(new Event("Timer (" + name + ") length set to " + time + " seconds."));
    }

    public void setTimeLeft(int time) {
        this.timeLeft = time;
    }

    public void setName(String name) {
        EventLog.getInstance().logEvent(new Event("Timer (" + this.name + ") name set to " + name));
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    // ----------------- JSON Methods -------------------
    // modelled off of the JsonSerializationDemo
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("initialTime", initialTime);
        return json;
    }

}
