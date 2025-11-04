package ui.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;

// represents the app logo that displays when the app is run
public class LogoGUI {

    private JFrame frame;
    private JLabel label;
    private ImageIcon image;

    private int seconds;

    // MODIFIES: image, frame, label, seconds
    // EFFECTS: sets image, initializes frame, and runs timer
    public LogoGUI() {
        image = new ImageIcon("./data/TimeSync.png");
        seconds = 3;
        initialize();
        run();
    }

    // MODIFIES: frame, label
    // EFFECTS: initializes the gui
    public void initialize() {
        frame = new JFrame();

        label = new JLabel(image);

        frame.add(label);
        frame.pack();
        frame.setVisible(true);
    }

    // MODIFIES: seconds
    // EFFECTS: runs the timer for seconds and then starts the loading screen
    public void run() {
        Timer t = new Timer(1000, null);
        t.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (seconds <= 0) {
                    t.stop();
                    new LoadGUI();
                    frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
                } else {
                    seconds--;
                }
            }

        });

        t.start();
    }
}
