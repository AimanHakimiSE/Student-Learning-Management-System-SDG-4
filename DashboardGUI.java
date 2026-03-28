import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DashboardGUI {

    JFrame frame;
    JTable table;
    DefaultTableModel model;
    JPanel contentPanel;

    public DashboardGUI() {

        frame = new JFrame("SLMS Dashboard");
        frame.setSize(1000, 600);
        frame.setLayout(new BorderLayout());

        // ===== HEADER =====
        JLabel header = new JLabel("SMART LEARNING MANAGEMENT SYSTEM", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setForeground(Color.WHITE);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(44, 62, 80));
        headerPanel.add(header, BorderLayout.CENTER);

        frame.add(headerPanel, BorderLayout.NORTH);

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel(new GridLayout(6,1,10,10));
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setPreferredSize(new Dimension(200,0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        JButton btnStudent = createSidebarButton("Add Student");
        JButton btnTeacher = createSidebarButton("Add Teacher");
        JButton btnCourse = createSidebarButton("Add Course");
        JButton btnAssign = createSidebarButton("Add Assignment");
        JButton btnView = createSidebarButton("View Data");
        JButton btnSave = createSidebarButton("Save");

        sidebar.add(btnStudent);
        sidebar.add(btnTeacher);
        sidebar.add(btnCourse);
        sidebar.add(btnAssign);
        sidebar.add(btnView);
        sidebar.add(btnSave);

        frame.add(sidebar, BorderLayout.WEST);

        // ===== DASHBOARD PANEL =====
        contentPanel = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(52,152,219),
                        0, getHeight(), new Color(236,240,241)
                );

                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        // ===== TITLE =====
        JLabel welcome = new JLabel("Dashboard Panel", JLabel.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        welcome.setForeground(Color.WHITE);
        welcome.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        contentPanel.add(welcome, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel();
        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("System Data"));

        contentPanel.add(scroll, BorderLayout.CENTER);

        frame.add(contentPanel, BorderLayout.CENTER);

        // ===== ACTIONS =====
        btnStudent.addActionListener(e -> addStudent());
        btnTeacher.addActionListener(e -> addTeacher());
        btnCourse.addActionListener(e -> addCourse());
        btnAssign.addActionListener(e -> addAssignment());
        btnView.addActionListener(e -> loadTable());
        btnSave.addActionListener(e -> {
            FileHandler.save();
            JOptionPane.showMessageDialog(frame, "Saved!");
        });

        frame.setVisible(true);
    }

    // ===== BUTTON STYLE =====
    private JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41,128,185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52,152,219));
            }
        });

        return btn;
    }

    // ===== FUNCTIONS =====
    private void addStudent() {
        String name = JOptionPane.showInputDialog("Name:");
        int id = Integer.parseInt(JOptionPane.showInputDialog("ID:"));
        String course = JOptionPane.showInputDialog("Course:");
        SystemManager.addUser(new Student(name,id,course));
    }

    private void addTeacher() {
        String name = JOptionPane.showInputDialog("Name:");
        int id = Integer.parseInt(JOptionPane.showInputDialog("ID:"));
        String subject = JOptionPane.showInputDialog("Subject:");
        SystemManager.addUser(new Teacher(name,id,subject));
    }

    private void addCourse() {
        String cname = JOptionPane.showInputDialog("Course:");
        String tname = JOptionPane.showInputDialog("Teacher:");
        SystemManager.addCourse(new Course(cname,tname));
    }

    private void addAssignment() {
        String title = JOptionPane.showInputDialog("Title:");
        String d = JOptionPane.showInputDialog("Deadline:");
        SystemManager.addAssignment(new Assignment(title,d));
    }

    private void loadTable() {
        model.setRowCount(0);
        model.setColumnIdentifiers(new String[]{"Type","Details"});

        for(User u : SystemManager.getUsers())
            model.addRow(new String[]{"User", u.displayInfo()});

        for(Course c : SystemManager.getCourses())
            model.addRow(new String[]{"Course", c.toString()});

        for(Assignment a : SystemManager.getAssignments())
            model.addRow(new String[]{"Assignment", a.toString()});
    }
}