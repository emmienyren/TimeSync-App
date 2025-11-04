package ui.gui;

import model.log.Event;
import model.log.EventLog;

public class LogPrinter {

    public void printLog(EventLog el) {
        for (Event e : el) {
            System.out.println("\n" + e.getDate());
            System.out.println(e.getDescription());
        }
    }
}
