import java.awt.*;
import javax.swing.*;

public class LoginGUI {

    public LoginGUI() {

        JFrame f = new JFrame("SLMS Login");
        f.setSize(400, 300);
        f.setLocationRelativeTo(null);
        f.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        JLabel title = new JLabel("Welcome to SLMS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JTextField user = new JTextField();
        user.setBorder(BorderFactory.createTitledBorder("Username"));

        JPasswordField pass = new JPasswordField();
        pass.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton login = new JButton("Login");

        panel.add(title);
        panel.add(user);
        panel.add(pass);
        panel.add(login);

        f.add(panel);

        login.addActionListener(e -> {
            if(user.getText().equals("admin") && new String(pass.getPassword()).equals("1234")) {
                f.dispose();
                DashboardGUI dashboard = new DashboardGUI();
            } else {
                JOptionPane.showMessageDialog(f, "Invalid Login");
            }
        });

        f.setVisible(true);
    }
}