import java.awt.*;
import javax.swing.*;

public class MainGUI {

    public static void main(String[] args) {

        // Frame
        JFrame frame = new JFrame("Smart Learning Management System (SLMS)");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ===== TITLE PANEL =====
        JLabel title = new JLabel("SMART LEARNING MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        title.setOpaque(true);
        title.setBackground(new Color(30, 144, 255));
        title.setForeground(Color.WHITE);

        frame.add(title, BorderLayout.NORTH);

        // ===== BUTTON PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton addStudent = new JButton("Add Student");
        JButton addTeacher = new JButton("Add Teacher");
        JButton addCourse = new JButton("Add Course");
        JButton addAssignment = new JButton("Add Assignment");
        JButton view = new JButton("View Data");
        JButton save = new JButton("Save Data");

        JButton[] buttons = {addStudent, addTeacher, addCourse, addAssignment, view, save};

        for (JButton btn : buttons) {
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setBackground(new Color(70, 130, 180));
            btn.setForeground(Color.WHITE);
            panel.add(btn);
        }

        frame.add(panel, BorderLayout.CENTER);

        // ===== OUTPUT AREA =====
        JTextArea output = new JTextArea();
        output.setFont(new Font("Consolas", Font.PLAIN, 13));
        output.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createTitledBorder("System Output"));

        frame.add(scrollPane, BorderLayout.SOUTH);

        // ===== BUTTON ACTIONS =====

        addStudent.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog(frame, "Enter Student Name:");
                int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter ID:"));
                String course = JOptionPane.showInputDialog(frame, "Enter Course:");

                SystemManager.addUser(new Student(name, id, course));
                output.setText("✔ Student added successfully!");
            } catch (Exception ex) {
                output.setText("❌ Invalid input!");
            }
        });

        addTeacher.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog(frame, "Enter Teacher Name:");
                int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter ID:"));
                String subject = JOptionPane.showInputDialog(frame, "Enter Subject:");

                SystemManager.addUser(new Teacher(name, id, subject));
                output.setText("✔ Teacher added successfully!");
            } catch (Exception ex) {
                output.setText("❌ Invalid input!");
            }
        });

        addCourse.addActionListener(e -> {
            String cname = JOptionPane.showInputDialog(frame, "Course Name:");
            String tname = JOptionPane.showInputDialog(frame, "Teacher Name:");

            SystemManager.addCourse(new Course(cname, tname));
            output.setText("✔ Course added successfully!");
        });

        addAssignment.addActionListener(e -> {
            String titleA = JOptionPane.showInputDialog(frame, "Assignment Title:");
            String deadline = JOptionPane.showInputDialog(frame, "Deadline:");

            SystemManager.addAssignment(new Assignment(titleA, deadline));
            output.setText("✔ Assignment added successfully!");
        });

        view.addActionListener(e -> {
            output.setText(SystemManager.viewAllData());
        });

        save.addActionListener(e -> {
            FileHandler.save();
            output.setText("💾 Data saved successfully!");
        });

        frame.setVisible(true);
    }
}