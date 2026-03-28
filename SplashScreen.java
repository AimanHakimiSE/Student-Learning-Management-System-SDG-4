import java.awt.*;
import javax.swing.*;

public class SplashScreen {

    public SplashScreen() {

        JFrame frame = new JFrame();
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setUndecorated(true);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BorderLayout());

        // LOGO / TITLE
        JLabel title = new JLabel("SLMS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 40));
        title.setForeground(new Color(25, 118, 210));

        JLabel subtitle = new JLabel("Smart Learning Management System", JLabel.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // LOADING BAR
        JProgressBar bar = new JProgressBar();
        bar.setIndeterminate(true);

        panel.add(title, BorderLayout.CENTER);
        panel.add(subtitle, BorderLayout.NORTH);
        panel.add(bar, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);

        // DELAY THEN OPEN LOGIN
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {}

        frame.dispose();
        LoginGUI loginGUI = new LoginGUI();
    }

    public static void main(String[] args) {
        SplashScreen splashScreen = new SplashScreen();
    }
}