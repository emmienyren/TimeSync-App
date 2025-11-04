package ui.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import model.Session;
import model.log.EventLog;
import persistence.JsonWriter;

// represents the prompt to save data to file when app is closed
public class SaveGUI {
    private static final Color BG_COLOUR = new Color(230, 170, 104);
    private static final Color BUTTON_COLOUR = new Color(127, 176, 105);
    private static final Color BORDER_COLOUR = new Color(90, 134, 70);
    private static final int WIDTH = 600;
    private static final int HEIGHT = 200;
    private static final Font TITLE_FONT = new Font("Wide Latin", Font.PLAIN, 17);
    private static final Font NORMAL_FONT = new Font("Yu Gothic", Font.BOLD, 30);

    private static final String JSON_STORE = "./data/timesync.json";

    private JsonWriter jsonWriter;
    private Session timerSession;

    JFrame frame;
    JPanel panel;
    JLabel question;
    JPanel buttonPanel;
    JButton yes;
    JButton no;

    // MODIFIES: j components
    // EFFECTS: if user so chooses, saves session to file
    public SaveGUI(Session session) {
        jsonWriter = new JsonWriter(JSON_STORE);
        timerSession = session;
        initialize();
    }

    // MODIFIES: j components
    // EFFECTS: initializes save session gui
    public void initialize() {
        frame = new JFrame();
        frame.setTitle("Save Session?");
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel(new GridLayout(2, 1));
        panel.setBackground(BG_COLOUR);
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));

        question = new JLabel("Would you like to save your Session?", SwingConstants.CENTER);
        question.setFont(TITLE_FONT);

        makeButtons();

        buttonPanel = new JPanel(new GridLayout());

        buttonPanel.add(yes);
        buttonPanel.add(no);

        panel.add(question);
        panel.add(buttonPanel);

        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }

    // MODIFIES: yes, no
    // EFFECTS: creates yes and no buttons
    private void makeButtons() {
        yes = new JButton("Yes");
        initializeButton(yes);
        yes.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                LogPrinter lp = new LogPrinter();
                lp.printLog(EventLog.getInstance());
                frame.setVisible(false);
                saveSession();
            }

        });

        no = new JButton("No");
        initializeButton(no);
        no.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                LogPrinter lp = new LogPrinter();
                lp.printLog(EventLog.getInstance());
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            }

        });
    }

    // MODIFIES: button
    // EFFECTS: sets button to have the desired colour, font, and border
    public void initializeButton(JButton button) {
        button.setFont(NORMAL_FONT.deriveFont(Font.BOLD));
        button.setBackground(BUTTON_COLOUR);
        button.setBorder(BorderFactory.createLineBorder(BORDER_COLOUR));
    }

    // EFFECTS: saves session to file
    private void saveSession() {
        try {
            jsonWriter.open();
            jsonWriter.write(timerSession);
            jsonWriter.close();
            frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
        } catch (IOException e) {
            System.out.println("Saving to file failed.");
        }
    }
}
