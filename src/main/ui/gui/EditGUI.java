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

// represents the edit timer menu
public class EditGUI {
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
    private JPanel deletePanel;
    private JButton deleteButton;
    private JButton acceptChanges;

    private int index;
    private TimeSyncAppGUI gui;

    // REQUIRES: 0 <= index < # timers in session
    // MODIFIES: this, TimeSyncAppGUI
    // EFFECTS: displays the timer edit gui, edits the timer at index
    EditGUI(int index, TimeSyncAppGUI gui) {
        this.index = index;
        this.gui = gui;
        initialize();
    }

    // MODIFIES: j components
    // EFFECTS: sets up the gui and creates actions for the buttons
    public void initialize() {
        frame = new JFrame();
        frame.setTitle("TimeSync");
        frame.setSize(WIDTH, HEIGHT);

        panel = new JPanel(new GridLayout(4, 1));
        panel.setBackground(BG_COLOUR);

        // title text
        label = new JLabel("Timer Edit Menu", SwingConstants.CENTER);
        label.setFont(TITLE_FONT);

        // name panel
        makeNamePanel();

        // time panel
        makeTimePanel();

        // delete panel
        makeDeletePanel();

        panel.add(label);
        panel.add(namePanel);
        panel.add(timePanel);
        panel.add(deletePanel);

        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }

    // MODIFIES: deletePanel
    // EFFECTS: creates deletePanel and adds buttons to it
    private void makeDeletePanel() {
        deletePanel = new JPanel(new GridLayout(1, 2));

        makeButtons();

        deletePanel.add(deleteButton);
        deletePanel.add(acceptChanges);
    }

    // MODIFIES: deleteButton and acceptChanges
    // EFFECTS: creates, initializes, and adds action listeners to buttons
    private void makeButtons() {
        deleteButton = new JButton("Delete Timer");
        initializeButton(deleteButton);
        deleteButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                gui.removeTimer(index);
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            }

        });

        acceptChanges = new JButton("Apply Changes");
        initializeButton(acceptChanges);
        acceptChanges.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameInput.getText();
                String time = timeInput.getText();
                int initialTime = Integer.parseInt(time);

                gui.editTimer(index, name, initialTime);
                frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
            }

        });
    }

    // MODIFIES: timePanel, timeText, timeInput
    // EFFECTS: sets up the timePanel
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
    // EFFECTS: sets up the namePanel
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
