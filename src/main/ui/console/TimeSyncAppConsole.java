package ui.console;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import model.Session;
import model.MyTimer;
import persistence.JsonReader;
import persistence.JsonWriter;

// A timer application
// code based on the given TellerApp example: 
//      https://github.students.cs.ubc.ca/CPSC210/TellerApp
// and the JsonSerializationDemo:
//      https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class TimeSyncAppConsole {
    private static final String JSON_STORE = "./data/timesync.json";
    private Scanner input;
    private Session timerSession;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    // EFFECTS: runs the timesync application
    public TimeSyncAppConsole() {
        initializeSession();
        runTimeSync();
    }

    // MODIFIES: this
    // EFFECTS: initializes a Session
    private void initializeSession() {
        timerSession = new Session();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
        jsonReader = new JsonReader(JSON_STORE);
        jsonWriter = new JsonWriter(JSON_STORE);

    }

    // -------------------- Main Menu Methods ------------------------
    // MODIFIES: this
    // EFFECTS: displays the home menu and processes user input
    private void runTimeSync() {
        boolean running = true;
        String command = null;

        runLoadingMenu();

        while (running) {
            displayHomeMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                running = false;
                quitMenu();
            } else {
                processHomeCommand(command);
            }
        }
        System.out.println("\nThank you for using TimeSync!");
    }

    // ----------------- Loading Menu Methods ----------------------
    // EFFECTS: displays the loading menu of options to user
    private void runLoadingMenu() {
        boolean running = true;
        String command = null;

        while (running) {
            System.out.println("\nWould you like to load your previously saved session? (y/n)");
            command = input.next();
            command = command.toLowerCase();

            if ((command.equals("y")) || (command.equals("n"))) {
                running = false;
                processLoadCommand(command);
            } else {
                System.out.println("\nThis input is not valid. Please input either y (yes) or n (no).");
            }
        }
    }

    private void processLoadCommand(String command) {
        if (command.equals("y")) {
            try {
                timerSession = jsonReader.read();
                System.out.println("Session has been loaded from " + JSON_STORE + "!");
            } catch (IOException e) {
                System.out.println("Unable to read from file: " + JSON_STORE);
            }
        }
    }

    // ------------------ Home Menu Methods ----------------------
    // EFFECTS: displays home menu of options to user
    private void displayHomeMenu() {
        System.out.println("\nMain Menu - What would you like to do?");
        System.out.println("\ta -> add a new timer");
        System.out.println("\te -> edit a timer");
        System.out.println("\tv -> view timers in session");
        System.out.println("\tc -> clear all timers in session");
        System.out.println("\tt -> view total time of session");
        System.out.println("\ts -> start session");
        System.out.println("\tq -> quit app");
    }

    // MODIFIES: this
    // EFFECTS: processes home user command
    private void processHomeCommand(String command) {
        if (command.equals("a")) {
            runAddTimer();
        } else if (command.equals("e")) {
            editTimer();
        } else if (command.equals("v")) {
            printOutTimers();
        } else if (command.equals("c")) {
            clearTimers();
        } else if (command.equals("t")) {
            printTotal();
        } else if (command.equals("s")) {
            startSession();
        } else {
            System.out.println("\nThis input is not valid. Please input one of the characters shown below.");
        }
    }

    // -------------------- Add Timer Methods ------------------------
    // MODIFIES: this
    // EFFECTS: displays the add timer menu and processes user input
    private void runAddTimer() {
        boolean running = true;
        String command = null;

        MyTimer timer = new MyTimer(30, "Timer");

        while (running == true) {
            displayTimerMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("c")) {
                running = false;
            } else if (command.equals("a")) {
                running = false;
                timerSession.addTimer(timer);
                System.out.println("\nTimer has been added to this session!");
            } else {
                processTimerCommand(command, timer);
            }
        }
    }

    // EFFECTS: displays timer menu of options to user
    private void displayTimerMenu() {
        System.out.println("\nTimer Creation Menu - What would you like to do?");
        System.out.println("\tn -> set timer name");
        System.out.println("\tl -> set timer length");
        System.out.println("\ta -> add timer to session");
        System.out.println("\tc -> cancel adding timer");
    }

    // MODIFIES: this, timer
    // EFFECTS: processes user input
    private void processTimerCommand(String command, MyTimer timer) {
        if (command.equals("n")) {
            setTimerName(timer);
        } else if (command.equals("l")) {
            setTimerLength(timer);
        } else if (!command.equals("c")) {
            System.out.println("\nThis input is invalid. Please input one of the characters shown below.");
        }
    }

    // -------- Set Name Methods ---------
    // MODIFIES: this, timer
    // EFFECTS: sets timer name to user input
    private void setTimerName(MyTimer timer) {
        String name = enterTimerName();
        timer.setName(name);
        System.out.println("\nTimer name has been set to " + name + "!");
    }

    // EFFECTS: gets user inputted timer name
    private String enterTimerName() {
        System.out.println("\nWhat would you like to name this timer?");
        String name = input.next();
        return name;
    }

    // -------- Set Length Methods ---------
    // MODIFIES: this, timer
    // EFFECTS: sets timer length to user input
    private void setTimerLength(MyTimer timer) {
        int length = enterTimerLength();
        timer.setInitialTime(length);
        timer.setTimeLeft(length);
        System.out.println("\nTimer length has been set to:");
        printTime(length);
    }

    // EFFECTS: gets user inputted timer length
    private int enterTimerLength() {
        boolean running = true;
        String command = null;
        int length = 0;
        while (running == true) {
            System.out.println("\nHow long would you like this timer to run for?");
            System.out.println("\th -> pick the number of hours");
            System.out.println("\tm -> pick the number of minutes");
            System.out.println("\ts -> pick the number of seconds");
            System.out.println("\tr -> return to timer menu");
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("r")) {
                running = false;
            } else {
                length = length + processLengthCommand(command);
            }
        }
        return length;
    }

    // EFFECTS: processes user input
    private int processLengthCommand(String command) {
        if (command.equals("h")) {
            return (getHourInput() * 3600);
        } else if (command.equals("m")) {
            return (getMinuteInput() * 60);
        } else if (command.equals("s")) {
            return getSecondInput();
        } else {
            System.out.println("\nThis input is invalid");
            return 0;
        }
    }

    // REQUIRES: user input is a integer
    // EFFECTS get user hour input
    private int getHourInput() {
        boolean running = true;
        int num = 0;

        while (running == true) {
            System.out.println("\nHow many hours?");
            while (!input.hasNextInt()) {
                input.next();
                System.out.println("Please enter an integer: ");
            }
            num = input.nextInt();
            if (num >= 0) {
                running = false;
            } else {
                System.out.println("\nThis input is invalid.");
            }
        }

        return num;
    }

    // REQUIRES: user input is a integer
    // EFFECTS get user minute input
    private int getMinuteInput() {
        boolean running = true;
        int num = 0;

        while (running == true) {
            System.out.println("\nHow many minutes?");
            while (!input.hasNextInt()) {
                input.next();
                System.out.println("Please enter an integer: ");
            }
            num = input.nextInt();
            if ((60 > num) && (num >= 0)) {
                running = false;
            } else {
                System.out.println("\nThis input is invalid.");
            }
        }

        return num;
    }

    // REQUIRES: user input is a integer
    // EFFECTS get user second input
    private int getSecondInput() {
        boolean running = true;
        int num = 0;

        while (running == true) {
            System.out.println("\nHow many seconds?");
            while (!input.hasNextInt()) {
                input.next();
                System.out.println("Please enter an integer: ");
            }
            num = input.nextInt();
            if ((60 > num) && (num >= 0)) {
                running = false;
            } else {
                System.out.println("\nThis input is invalid.");
            }
        }

        return num;
    }

    // ------------------------- Edit Timer Methods ------------------------------
    // REQUIRES: user input is a integer
    // MODIFIES: this
    // EFFECTS: takes user inputted integer and opens edit menu for that timer
    private void editTimer() {
        if (timerSession.getNumTimers() == 0) {
            System.out.println("\nThere are no timers in this session.");
        } else {
            boolean running = true;
            int timerToEdit = 0;
            List<MyTimer> timers = timerSession.getTimers();

            while (running == true) {
                System.out.println("\nWhich timer would you like to edit? Input the timer's number.");
                while (!input.hasNextInt()) {
                    input.next();
                    System.out.println("Please enter an integer: ");
                }
                timerToEdit = (input.nextInt() - 1);

                if ((0 <= timerToEdit) && (timerToEdit < timers.size())) {
                    running = false;
                    MyTimer t = timers.get(timerToEdit);
                    runEditMenu(t);
                }
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: displays edit menu and processes user input
    private void runEditMenu(MyTimer t) {
        boolean running = true;
        String command = null;

        while (running == true) {
            displayEditMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("r")) {
                running = false;
            } else {
                processEditCommand(command, t);
                running = false;
            }
        }
    }

    // EFFECTS: displays the edit menu
    private void displayEditMenu() {
        System.out.println("\nTimer Edit Menu - What would you like to do?");
        System.out.println("\tn -> change name");
        System.out.println("\tl -> change length");
        System.out.println("\td -> delete timer");
        System.out.println("\tr -> return to main menu");
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void processEditCommand(String command, MyTimer t) {
        if (command.equals("n")) {
            setTimerName(t);
        } else if (command.equals("l")) {
            setTimerLength(t);
        } else if (command.equals("d")) {
            timerSession.removeTimer(t);
            System.out.println("\nTimer has been deleted!");
        } else {
            System.out.println("\nThis input is invalid. Please input one of the characters shown below.");
        }
    }

    // -------------------------- Print Timer Methods -----------------------------
    // EFFECTS: prints out information about each timer in list
    private void printOutTimers() {
        if (timerSession.getNumTimers() == 0) {
            System.out.println("\nThere are no timers in this session.");
        } else {
            List<MyTimer> timers = timerSession.getTimers();
            for (int i = 0; i < timers.size(); i++) {
                MyTimer t = timers.get(i);
                System.out.println("_______________");
                System.out.println("\nTimer " + (i + 1) + ":");
                System.out.println("\nName: ");
                System.out.println(t.getName());
                int time = t.getTimeLeft();
                System.out.println("\nLength: ");
                printTime(time);
            }
        }
    }

    // -------------------------- Clear Timers Methods ----------------------------
    // MODIFIES: this
    // EFFECTS: clears all timers in the session
    private void clearTimers() {
        boolean running = true;
        String command = null;

        while (running == true) {
            System.out.println("\nAre you sure you'd like to delete all timers? This action is ireversible.");
            System.out.println("\ty -> yes");
            System.out.println("\tn -> no");
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("y")) {
                timerSession.clearAllTimers();
                System.out.println("\nAll timers have been deleted.");
                running = false;
            } else if (command.equals("n")) {
                running = false;
            } else {
                System.out.println("\nThis input is invalid. Please input one of the characters shown below.");
            }
        }
    }

    // -------------------------- Print Total Methods ------------------------------
    // EFFECTS: print the total amount of time in the session
    private void printTotal() {
        int t = timerSession.totalTime();
        System.out.println("\nThe total time of this session is:");
        printTime(t);
    }

    // REQUIRES: t >= 0
    // EFFECTS: prints out time left in hour:minute:second format
    private void printTime(int t) {
        int hours = (t / 3600);
        int minutes = ((t - (hours * 3600)) / 60);
        int seconds = (t - (hours * 3600) - (minutes * 60));
        if ((seconds < 10) && (minutes < 10)) {
            System.out.println(hours + ":" + 0 + minutes + ":" + 0 + seconds);
        } else if (seconds < 10) {
            System.out.println(hours + ":" + minutes + ":" + 0 + seconds);
        } else if (minutes < 10) {
            System.out.println(hours + ":" + 0 + minutes + ":" + seconds);
        } else {
            System.out.println(hours + ":" + minutes + ":" + seconds);
        }
    }

    // -------------------------- Start Session Methods ----------------------------
    // MODIFIES: this
    // EFFECTS: starts the session
    private void startSession() {
        boolean running = true;
        while (running == true) {
            List<MyTimer> timers = timerSession.getTimers();
            if (timers.size() == 0) {
                System.out.println("\nThere are no timers in this session.");
                running = false;
            } else {
                doSession(timers);
                running = false;
                System.out.println("\nSession complete!");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: run each timer one after the other, printing to the console
    private void doSession(List<MyTimer> timers) {
        int i = 1;
        for (MyTimer t : timers) {
            t.startTimer();
            System.out.println("\nTimer " + i + ": " + t.getName());
            while (t.getDone() == false) {
                int time = t.getTimeLeft();
                printTime(time);
                t.updateTimer();

                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    System.out.println("Timer was interrupted!");
                }
            }
            System.out.println("\nTimer " + i + " is done.");
            i++;
            t.resetTimer();
        }
    }

    // ------------------------ Quit and Save Methods -------------------------
    // EFFECTS: runs the quit menu
    private void quitMenu() {
        boolean running = true;
        String command = null;

        while (running) {
            System.out.println("Would you like to save this session? (y/n)");
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("n")) {
                running = false;
            } else if (command.equals("y")) {
                running = false;
                saveSession();
            } else {
                System.out.println("\nThis input is not valid. Please input either y (yes) or n (no).");
            }
        }
    }

    // EFFECTS: saves session to file
    private void saveSession() {
        try {
            jsonWriter.open();
            jsonWriter.write(timerSession);
            jsonWriter.close();
            System.out.println("Saved session to " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Could not save session to: " + JSON_STORE);
        }
    }

}
