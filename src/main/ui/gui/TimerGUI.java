package ui.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

// represents the display of a timer countdown
public class TimerGUI {
    private static final Color BG_COLOUR = new Color(230, 170, 104);
    private static final Color BUTTON_COLOUR = new Color(127, 176, 105);
    private static final int WIDTH = 400;
    private static final int HEIGHT = 150;
    private static final Font TITLE_FONT = new Font("Wide Latin", Font.BOLD, 40);
    private static final Font NORMAL_FONT = new Font("Yu Gothic", Font.PLAIN, 22);

    private JFrame frame;
    private JPanel panel;
    private JLabel label;
    private JLabel timerName;

    private int time;
    private int correctTime;
    private String name;

    // REQUIRES: t >= 0, ct >= t
    // MODIFIES: j components
    // EFFECTS: displays timer gui
    TimerGUI(int t, int ct, String name) {
        time = t;
        correctTime = ct;
        this.name = name;
        initialize();
        run();
    }

    // MODIFIES: j components
    // EFFECTS: initializes gui
    public void initialize() {
        frame = new JFrame();
        frame.setTitle("TimeSync");
        frame.setPreferredSize(new Dimension(WIDTH, HEIGHT));

        panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOUR);

        // timer text
        String timeDisplay = getTimeDisplay(time);
        label = new JLabel(timeDisplay, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);

        // timer name
        timerName = new JLabel(name);
        timerName.setFont(NORMAL_FONT);
        timerName.setBackground(BUTTON_COLOUR);
        timerName.setOpaque(true);

        panel.add(timerName, BorderLayout.PAGE_START);
        panel.add(label, BorderLayout.CENTER);

        frame.add(panel);
        frame.pack();
        frame.setVisible(false);
    }

    // REQUIRES: t >= 0
    // EFFECTS: create a string of t displayed as hours:minutes:seconds
    private String getTimeDisplay(int t) {
        int hours = (t / 3600);
        int minutes = ((t - (hours * 3600)) / 60);
        int seconds = (t - (hours * 3600) - (minutes * 60));

        if ((seconds < 10) && (minutes < 10)) {
            return (hours + ":" + 0 + minutes + ":" + 0 + seconds);
        } else if (seconds < 10) {
            return (hours + ":" + minutes + ":" + 0 + seconds);
        } else if (minutes < 10) {
            return (hours + ":" + 0 + minutes + ":" + seconds);
        } else {
            return (hours + ":" + minutes + ":" + seconds);
        }
    }

    // MODIFIES: frame, label
    // EFFECTS: updates the label each second to display a timer countdown, then
    // exits
    public void run() {
        Timer timer = new Timer(0, null);

        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (time == correctTime) {
                    frame.setVisible(true);
                    String timeDisplay = getTimeDisplay(time);
                    label.setText(timeDisplay);
                    time--;
                } else if (time >= 0) {
                    String timeDisplay = getTimeDisplay(time);
                    label.setText(timeDisplay);
                    time--;
                } else {
                    timer.stop();
                    frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
                }
            }

        });

        timer.setDelay(1000);
        timer.start();
    }

}
