package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

import model.Session;
import model.MyTimer;

// represents the main TimeSync menu
public class TimeSyncAppGUI {
    private static final Color BG_COLOUR = new Color(230, 170, 104);
    private static final Color BUTTON_COLOUR = new Color(127, 176, 105);
    private static final Color BORDER_COLOUR = new Color(90, 134, 70);
    private static final Color TIMER_COLOUR = new Color(236, 228, 183);
    private static final Color TIMER_LABEL_COLOUR = new Color(211, 97, 53);
    private static final int WIDTH = 600;
    private static final int HEIGHT = 500;
    private static final Font TITLE_FONT = new Font("Wide Latin", Font.BOLD, 30);
    private static final Font NORMAL_FONT = new Font("Yu Gothic", Font.PLAIN, 15);

    private JFrame frame;
    private JPanel mainPanel;
    private JLabel title;
    private JPanel middlePanel;
    private JPanel timerPanel;
    private JLabel timerLabel;
    private JList<MyTimer> timers;
    private JPanel editPanel;
    private JButton newTimerButton;
    private JButton editTimerButton;
    private JButton clearAllButton;
    private JPanel bottomPanel;
    private JButton startSessionButton;
    private DefaultListModel<MyTimer> myList;

    private TimeSyncAppGUI gui = this;
    private Session session;

    // MODIFIES: j components
    // EFFECTS: initializes and displays the GUI
    public TimeSyncAppGUI(Session s) {
        this.session = s;
        initialize();
    }

    // MODIFIES: j components
    // EFFECTS: initializes the GUI
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("TimeSync");
        frame.setPreferredSize(new Dimension(WIDTH, HEIGHT));

        // ------------ main panel ----------------
        mainPanel = new JPanel(new GridLayout(3, 1));
        mainPanel.setBackground(BG_COLOUR);

        // title label
        title = new JLabel("TIMESYNC", SwingConstants.CENTER);
        title.setFont(TITLE_FONT);

        // -------------- middle panel -------------
        middlePanel = new JPanel(new GridLayout());
        middlePanel.setBorder(BorderFactory.createLineBorder(BG_COLOUR, 7));

        // ---- timer panel ----
        makeTimerPanel();

        // timer edit menu
        makeEditPanel();

        // ----- Bottom Panel ------
        makeBottomPanel();

        // ------- add components to panel -------
        addToPanel();

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                new SaveGUI(session);
                frame.setVisible(false);
            }
        });

        frame.add(mainPanel);
        frame.pack();
        frame.setVisible(true);
    }

    // MODIFIES: middlePanel, bottomPanel, mainPanel
    // EFFECTS: adds panels to each other
    private void addToPanel() {
        middlePanel.add(timerPanel);
        middlePanel.add(editPanel);

        bottomPanel.add(startSessionButton);

        mainPanel.add(title);
        mainPanel.add(middlePanel);
        mainPanel.add(bottomPanel);
    }

    // MODIFIES: j components
    // EFFECTS: initializes timerPanel with a label and a list of timers
    private void makeTimerPanel() {
        timerPanel = new JPanel(new BorderLayout());
        timerPanel.setBackground(TIMER_LABEL_COLOUR);

        timerLabel = new JLabel("Timers in Session", SwingConstants.CENTER);
        timerLabel.setFont(NORMAL_FONT.deriveFont(Font.BOLD));
        timerLabel.setAlignmentY(JLabel.CENTER_ALIGNMENT);

        // timer list
        myList = new DefaultListModel<>();
        makeSession();
        timers = new JList<>(myList);
        timers.setFont(NORMAL_FONT);
        timers.setBackground(TIMER_COLOUR);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setPreferredSize(new Dimension(10, 110));
        scrollPane.setViewportView(timers);

        timerPanel.add(timerLabel, BorderLayout.NORTH);
        timerPanel.add(scrollPane, BorderLayout.SOUTH);
    }

    // MODIFIES: editPanel
    // EFFECTS: initializes editPanel with 3 buttons
    private void makeEditPanel() {
        editPanel = new JPanel(new GridLayout(3, 1));

        // buttons
        makeNewTimerButton();

        makeEditTimerButton();

        makeClearAllButton();

        editPanel.add(newTimerButton);
        editPanel.add(editTimerButton);
        editPanel.add(clearAllButton);
    }

    // MODIFIES: clearAllButton
    // EFFECTS: initializes clearAllButton
    private void makeClearAllButton() {
        clearAllButton = new JButton("Clear All Timers");
        initializeButton(clearAllButton);
        clearAllButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                myList.removeAllElements();
                session.clearAllTimers();
            }

        });
    }

    // MODIFIES: editTimerButton
    // EFFECTS: initializes editTimerButton
    private void makeEditTimerButton() {
        editTimerButton = new JButton("Edit Timer");
        initializeButton(editTimerButton);
        editTimerButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                MyTimer t = timers.getSelectedValue();
                int index = timers.getSelectedIndex();
                if (!(t == null)) {
                    new EditGUI(index, gui);
                }
            }

        });
    }

    // MODIFIES: newTimerButton
    // EFFECTS: initializes newTimerButton
    private void makeNewTimerButton() {
        newTimerButton = new JButton("New Timer");
        initializeButton(newTimerButton);
        newTimerButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                new NewTimerGUI(gui);
            }

        });
    }

    // MODIFIES: bottomPanel
    // EFFECTS: initializes bottomPanel with startSessionButton
    private void makeBottomPanel() {
        bottomPanel = new JPanel(new GridLayout());

        // startSession button
        startSessionButton = new JButton("Start Session");
        initializeButton(startSessionButton);
        startSessionButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                new RunSession(session);
            }

        });
    }

    // MODIFIES: myList
    // EFFECTS: adds all timers from session to MyList
    private void makeSession() {
        List<MyTimer> timers = session.getTimers();
        for (MyTimer t : timers) {
            myList.addElement(t);
        }

    }

    // MODIFIES: button
    // EFFECTS: sets button to have the desired colour, font, and border
    public void initializeButton(JButton button) {
        button.setFont(NORMAL_FONT.deriveFont(Font.BOLD));
        button.setBackground(BUTTON_COLOUR);
        button.setBorder(BorderFactory.createLineBorder(BORDER_COLOUR));
    }

    // MODIFIES: myList, session
    // EFFECTS: adds t to MyList and to session
    public void addTimer(MyTimer t) {
        myList.addElement(t);
        session.addTimer(t);
    }

    // REQUIRES: 0 <= i < myList.size()
    // MODIFIES: myList, session
    // EFFECTS: removes the timer at index i from myList and session
    public void removeTimer(int i) {
        myList.remove(i);
        List<MyTimer> timers = session.getTimers();
        MyTimer timer = timers.get(i);
        session.removeTimer(timer);
    }

    // REQUIRES: 0 <= i < myList.size(), time >= 0
    // MODIFIES: timer
    // EFFECTS: edits timer's name and initialTime to be name and time
    public void editTimer(int i, String name, int time) {
        MyTimer timer = myList.get(i);
        timer.setName(name);
        timer.setInitialTime(time);
    }

}
