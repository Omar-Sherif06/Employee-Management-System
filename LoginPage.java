package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame implements ActionListener {
    JPanel mainpanel;
    JPanel loginpanel;
    JPanel Actionpanel;
    JLabel usernameLabel;
    JLabel passwordLabel;
    JTextField usernameField;
    JPasswordField passwordField;
    JLabel TopLabel;
    JLabel SubLabel;
    JButton loginButton;
    JButton ExitButton;

    private EmployeeManager employeeManager;
    private DepartmentManager departmentManager;

    public LoginPage() {
        this(new EmployeeManager(new FileHandler()), new DepartmentManager(new FileHandler()));
    }

    // Main constructor called from Main.java
    public LoginPage(EmployeeManager employeeManager, DepartmentManager departmentManager) {
        super("Employee Management System");
        this.employeeManager = employeeManager;
        this.departmentManager = departmentManager;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainpanel = new JPanel();
        mainpanel.setLayout(new GridBagLayout());
        mainpanel.setBackground(Color.decode("#E2E8F0"));

        loginpanel = new JPanel();
        loginpanel.setLayout(null);
        loginpanel.setBackground(Color.decode("#CBD5E1"));
        loginpanel.setPreferredSize(new Dimension(300, 320));
        loginpanel.setBorder(BorderFactory.createLineBorder(Color.decode("#94A3B8")));

        TopLabel = new JLabel("Employee Management System");
        TopLabel.setFont(new Font("Arial", Font.BOLD, 16));
        TopLabel.setBounds(25, 18, 250, 25);
        TopLabel.setForeground(Color.decode("#1E293B"));

        SubLabel = new JLabel("Please sign in to continue.");
        SubLabel.setBounds(85, 42, 140, 20);
        SubLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        SubLabel.setForeground(Color.decode("#475569"));

        Actionpanel = new JPanel();
        Actionpanel.setLayout(null);
        Actionpanel.setBackground(Color.WHITE);
        Actionpanel.setBorder(BorderFactory.createLineBorder(Color.decode("#94A3B8")));
        Actionpanel.setBounds(35, 75, 230, 220);

        usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        usernameLabel.setForeground(Color.decode("#1E293B"));
        usernameLabel.setBounds(20, 15, 190, 20);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
        usernameField.setBounds(20, 38, 190, 28);

        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        passwordLabel.setForeground(Color.decode("#1E293B"));
        passwordLabel.setBounds(20, 75, 190, 20);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
        passwordField.setBounds(20, 98, 190, 28);

        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        loginButton.setBackground(Color.decode("#1D4ED8"));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBounds(20, 140, 190, 30);
        loginButton.addActionListener(this);

        ExitButton = new JButton("Exit");
        ExitButton.setFont(new Font("Arial", Font.PLAIN, 12));
        ExitButton.setBackground(Color.decode("#E2E8F0"));
        ExitButton.setForeground(Color.decode("#1E293B"));
        ExitButton.setFocusPainted(false);
        ExitButton.setBounds(115, 178, 95, 26);
        ExitButton.addActionListener(this);

        // Add components to Actionpanel
        Actionpanel.add(usernameLabel);
        Actionpanel.add(usernameField);
        Actionpanel.add(passwordLabel);
        Actionpanel.add(passwordField);
        Actionpanel.add(loginButton);
        Actionpanel.add(ExitButton);

        // Assemble loginpanel and mainpanel
        loginpanel.add(TopLabel);
        loginpanel.add(SubLabel);
        loginpanel.add(Actionpanel);

        mainpanel.add(loginpanel, new GridBagConstraints());
        this.add(mainpanel);
        this.setSize(500, 500);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            if (user.equals("admin") && pass.equals("admin123")) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                this.dispose();
                new DashboardFrame(employeeManager, departmentManager);
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        } else if (e.getSource() == ExitButton) {
            System.exit(0);
        }
    }
}