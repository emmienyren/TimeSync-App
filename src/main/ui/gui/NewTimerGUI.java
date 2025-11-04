package ui.gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import model.MyTimer;

// represents the new timer creation menu
public class NewTimerGUI {
    private static final Color BG_COLOUR = new Color(230, 170, 104);
    private static final Color TIMER_COLOUR = new Color(236, 228, 183);
    private static final Color BUTTON_COLOUR = new Color(127, 176, 105);
    private static final Color BORDER_COLOUR = new Color(90, 134, 70);
    private static final int WIDTH = 600;
    private static final int HEIGHT = 500;
    private static final Font TITLE_FONT = new Font("Wide Latin", Font.BOLD, 20);
    private static final Font NORMAL_FONT = new Font("Yu Gothic", Font.PLAIN, 15);

    private JFrame frame;
    private JPanel panel;
    private JLabel label;
    private JPanel namePanel;
    private JTextArea nameText;
    private JTextField nameInput;
    private JPanel timePanel;
    private JTextArea timeText;
    private JTextField timeInput;
    private JPanel buttonPanel;
    private JButton addButton;
    private JButton cancelButton;

    private String name;
    private String initialTime;
    private TimeSyncAppGUI main;

    // MODIFIES: j components, main
    // EFFECTS: displays gui and adds new timer to main
    NewTimerGUI(TimeSyncAppGUI main) {
        this.main = main;
        initialize();
    }

    // MODIFIES: j components
    // EFFECTS: initializes gui and creates buttons
    public void initialize() {
        frame = new JFrame();
        frame.setTitle("TimeSync");
        frame.setSize(WIDTH, HEIGHT);

        panel = new JPanel(new GridLayout(4, 1));
        panel.setBackground(BG_COLOUR);

        // title text
        label = new JLabel("New Timer Menu", SwingConstants.CENTER);
        label.setFont(TITLE_FONT);

        // name panel
        makeNamePanel();

        // time panel
        makeTimePanel();

        // button panel
        makeButtonPanel();

        panel.add(label);
        panel.add(namePanel);
        panel.add(timePanel);
        panel.add(buttonPanel);

        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }

    // MODIFIES: buttonPanel
    // EFFECTS: makes buttonPanel
    private void makeButtonPanel() {
        buttonPanel = new JPanel(new GridLayout(1, 2));

        makeAddButton();

        makeCancelButton();

        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
    }

    // MODIFIES: cancelButton
    // EFFECTS: initializes cancelButton and adds action listener behaviour
    private void makeCancelButton() {
        cancelButton = new JButton("Cancel adding timer");
        initializeButton(cancelButton);
        cancelButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            }

        });
    }

    // MODIFIES: addButton
    // EFFECTS: initializes addButton
    private void makeAddButton() {
        addButton = new JButton("Add timer to session");
        initializeButton(addButton);
        addActionListenerToButton();
    }

    // MODIFIES: addButton
    // EFFECTS: adds action listener behaviour to addButton
    private void addActionListenerToButton() {
        addButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                name = nameInput.getText();
                initialTime = timeInput.getText();
                int time = Integer.parseInt(initialTime);
                MyTimer t;

                if (name == null) {
                    if (initialTime == null) {
                        t = new MyTimer(30, "Timer");
                    } else {
                        t = new MyTimer(time, "Timer");
                    }
                } else if (initialTime == null) {
                    t = new MyTimer(30, name);
                } else {
                    t = new MyTimer(time, name);
                }

                main.addTimer(t);
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            }

        });
    }

    // MODIFIES: timePanel, timeText, timeInput
    // EFFECTS: initializes timePanel
    private void makeTimePanel() {
        timePanel = new JPanel(new GridLayout(1, 2));

        timeText = new JTextArea("Time:");
        timeText.setAlignmentX(SwingConstants.CENTER);
        timeText.setEditable(false);
        timeText.setFont(NORMAL_FONT);
        timeText.setBackground(TIMER_COLOUR);

        timeInput = new JTextField();
        timeInput.setFont(NORMAL_FONT);

        timePanel.add(timeText);
        timePanel.add(timeInput);
    }

    // MODIFIES: namePanel, nameText, nameInput
    // EFFECTS: initializes namePanel
    private void makeNamePanel() {
        namePanel = new JPanel(new GridLayout(1, 2));

        nameText = new JTextArea("Name:");
        nameText.setAlignmentX(SwingConstants.CENTER);
        nameText.setEditable(false);
        nameText.setFont(NORMAL_FONT);
        nameText.setBackground(TIMER_COLOUR);

        nameInput = new JTextField();
        nameInput.setFont(NORMAL_FONT);

        namePanel.add(nameText);
        namePanel.add(nameInput);
    }

    // MODIFIES: button
    // EFFECTS: sets button to have the desired colour, font, and border
    public void initializeButton(JButton button) {
        button.setFont(NORMAL_FONT.deriveFont(Font.BOLD));
        button.setBackground(BUTTON_COLOUR);
        button.setBorder(BorderFactory.createLineBorder(BORDER_COLOUR));
    }

}
