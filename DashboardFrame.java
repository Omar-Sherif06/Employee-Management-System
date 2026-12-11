package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

public class DashboardFrame extends JFrame implements ActionListener {
    private EmployeeManager employeeManager;
    private DepartmentManager departmentManager;

    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    // Sidebar controls
    private JButton toggleSidebarBtn;
    private JLabel titleLabel;
    private JButton dashboardBtn;
    private JButton addEmployeeBtn;
    private JButton departmentsBtn;
    private JButton logoutBtn;
    private boolean isSidebarExpanded = true;

    // Dashboard KPI stat labels
    private JLabel totalEmpValueLabel;
    private JLabel fullTimeValueLabel;
    private JLabel partTimeValueLabel;
    private JLabel deptCountValueLabel;

    // Employee Directory controls
    private JTextField searchField;
    private JButton searchBtn;
    private JButton resetBtn;
    private JComboBox<String> deptFilterCombo;
    private JButton quickAddBtn;
    private JButton editEmpBtn;
    private JButton deleteEmpBtn;
    private JTable employeeTable;
    private DefaultTableModel tableModel;

    // Sub-panels
    private EmployeeFormPanel employeeFormPanel;
    private DepartmentManagementPage departmentManagementPage;

    public DashboardFrame(EmployeeManager employeeManager, DepartmentManager departmentManager) {
        super("Employee Management System - Dashboard");
        this.employeeManager = employeeManager;
        this.departmentManager = departmentManager;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Left Navigation Sidebar
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(null);
        sidebarPanel.setPreferredSize(new Dimension(210, 680));
        sidebarPanel.setBackground(Color.decode("#0F172A"));

        toggleSidebarBtn = new JButton("\u2630");
        toggleSidebarBtn.setBounds(12, 18, 36, 32);
        toggleSidebarBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        toggleSidebarBtn.setBackground(Color.decode("#1E293B"));
        toggleSidebarBtn.setForeground(Color.WHITE);
        toggleSidebarBtn.setFocusPainted(false);
        toggleSidebarBtn.setBorderPainted(false);
        toggleSidebarBtn.addActionListener(this);
        sidebarPanel.add(toggleSidebarBtn);

        titleLabel = new JLabel("EMS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(60, 20, 130, 28);
        sidebarPanel.add(titleLabel);

        dashboardBtn = createNavButton("Dashboard", 75);
        addEmployeeBtn = createNavButton("Add Employee", 125);
        departmentsBtn = createNavButton("Departments", 175);

        logoutBtn = createNavButton("Logout", 580);
        logoutBtn.setBackground(Color.decode("#991B1B"));

        sidebarPanel.add(dashboardBtn);
        sidebarPanel.add(addEmployeeBtn);
        sidebarPanel.add(departmentsBtn);
        sidebarPanel.add(logoutBtn);

        // 2. Center Content Area (CardLayout)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.decode("#F1F5F9"));

        JPanel dashboardOverviewPanel = buildDashboardOverviewPanel();

        employeeFormPanel = new EmployeeFormPanel(employeeManager, () -> {
            refreshDashboardData();
            cardLayout.show(contentPanel, "DASHBOARD");
        });

        departmentManagementPage = new DepartmentManagementPage(
            departmentManager,
            employeeManager,
            this::refreshDashboardData
        );

        contentPanel.add(dashboardOverviewPanel, "DASHBOARD");
        contentPanel.add(employeeFormPanel, "ADD_EMP");
        contentPanel.add(departmentManagementPage, "DEPARTMENTS");

        add(sidebarPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Load initial counts and table rows from backend
        refreshDashboardData();

        setVisible(true);
    }

    private JPanel buildDashboardOverviewPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.decode("#F1F5F9"));

        // Top Welcome Header
        JLabel welcomeLabel = new JLabel("Welcome, Admin");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setForeground(Color.decode("#0F172A"));
        welcomeLabel.setBounds(25, 20, 350, 30);
        panel.add(welcomeLabel);

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
        JLabel dateLabel = new JLabel("Date: " + today, SwingConstants.RIGHT);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        dateLabel.setForeground(Color.decode("#475569"));
        dateLabel.setBounds(670, 25, 195, 22);
        panel.add(dateLabel);

        // 4 Summary KPI Cards
        totalEmpValueLabel = createStatCard(panel, "Total Employees", "0", 25, 68);
        fullTimeValueLabel = createStatCard(panel, "Full-Time Staff", "0", 240, 68);
        partTimeValueLabel = createStatCard(panel, "Part-Time Staff", "0", 455, 68);
        deptCountValueLabel = createStatCard(panel, "Departments", "0", 670, 68);

        // Directory Card Container
        JPanel directoryPanel = new JPanel(null);
        directoryPanel.setBackground(Color.WHITE);
        directoryPanel.setBorder(BorderFactory.createLineBorder(Color.decode("#CBD5E1")));
        directoryPanel.setBounds(25, 175, 840, 445);
        panel.add(directoryPanel);

        JLabel dirTitle = new JLabel("Employee Directory");
        dirTitle.setFont(new Font("Arial", Font.BOLD, 16));
        dirTitle.setForeground(Color.decode("#0F172A"));
        dirTitle.setBounds(18, 14, 200, 24);
        directoryPanel.add(dirTitle);

        // Search & Filter Controls
        searchField = new JTextField();
        searchField.setToolTipText("Search by Employee ID or Full Name");
        searchField.setBounds(18, 48, 175, 30);
        directoryPanel.add(searchField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(199, 48, 78, 30);
        searchBtn.setBackground(Color.decode("#1D4ED8"));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.addActionListener(this);
        directoryPanel.add(searchBtn);

        deptFilterCombo = new JComboBox<>();
        deptFilterCombo.setBounds(285, 48, 150, 30);
        deptFilterCombo.addActionListener(this);
        directoryPanel.add(deptFilterCombo);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(442, 48, 70, 30);
        resetBtn.setBackground(Color.decode("#E2E8F0"));
        resetBtn.setForeground(Color.decode("#1E293B"));
        resetBtn.setFocusPainted(false);
        resetBtn.addActionListener(this);
        directoryPanel.add(resetBtn);

        quickAddBtn = new JButton("+ Add");
        quickAddBtn.setBounds(565, 48, 82, 30);
        quickAddBtn.setBackground(Color.decode("#0F172A"));
        quickAddBtn.setForeground(Color.WHITE);
        quickAddBtn.setFocusPainted(false);
        quickAddBtn.addActionListener(this);
        directoryPanel.add(quickAddBtn);

        editEmpBtn = new JButton("Edit");
        editEmpBtn.setBounds(654, 48, 80, 30);
        editEmpBtn.setBackground(Color.decode("#0284C7"));
        editEmpBtn.setForeground(Color.WHITE);
        editEmpBtn.setFocusPainted(false);
        editEmpBtn.addActionListener(this);
        directoryPanel.add(editEmpBtn);

        deleteEmpBtn = new JButton("Delete");
        deleteEmpBtn.setBounds(741, 48, 80, 30);
        deleteEmpBtn.setBackground(Color.decode("#DC2626"));
        deleteEmpBtn.setForeground(Color.WHITE);
        deleteEmpBtn.setFocusPainted(false);
        deleteEmpBtn.addActionListener(this);
        directoryPanel.add(deleteEmpBtn);

        // Employee JTable
        String[] columns = {"ID", "Full Name", "Age", "Department", "Position", "Type", "Monthly Salary (EGP)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);
        employeeTable.setRowHeight(28);
        employeeTable.setFont(new Font("Arial", Font.PLAIN, 12));
        employeeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        employeeTable.getTableHeader().setBackground(Color.decode("#E2E8F0"));
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Compact ID and Age columns; wider Full Name column
        employeeTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        employeeTable.getColumnModel().getColumn(0).setMaxWidth(60);
        employeeTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        employeeTable.getColumnModel().getColumn(2).setPreferredWidth(45);
        employeeTable.getColumnModel().getColumn(2).setMaxWidth(60);

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBounds(18, 92, 803, 335);
        directoryPanel.add(scrollPane);

        return panel;
    }

    private JLabel createStatCard(JPanel parent, String title, String initialValue, int x, int y) {
        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.decode("#CBD5E1")));
        card.setBounds(x, y, 195, 88);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Arial", Font.PLAIN, 12));
        titleLbl.setForeground(Color.decode("#475569"));
        titleLbl.setBounds(15, 12, 165, 20);
        card.add(titleLbl);

        JLabel valueLbl = new JLabel(initialValue);
        valueLbl.setFont(new Font("Arial", Font.BOLD, 24));
        valueLbl.setForeground(Color.decode("#0F172A"));
        valueLbl.setBounds(15, 38, 165, 32);
        card.add(valueLbl);

        parent.add(card);
        return valueLbl;
    }

    public void refreshDashboardData() {
        ArrayList<Employee> allEmployees = employeeManager.getAllEmployees();
        ArrayList<Departments> allDepartments = DepartmentManager.getAllDepartments();

        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Employee emp : allEmployees) {
            if (emp instanceof Fulltime) {
                fullTimeCount++;
            } else if (emp instanceof Parttime) {
                partTimeCount++;
            }
        }

        totalEmpValueLabel.setText(String.valueOf(allEmployees.size()));
        fullTimeValueLabel.setText(String.valueOf(fullTimeCount));
        partTimeValueLabel.setText(String.valueOf(partTimeCount));
        deptCountValueLabel.setText(String.valueOf(allDepartments.size()));

        deptFilterCombo.removeActionListener(this);
        deptFilterCombo.removeAllItems();
        deptFilterCombo.addItem("All Departments");
        for (Departments dept : allDepartments) {
            deptFilterCombo.addItem(dept.getName());
        }
        deptFilterCombo.addActionListener(this);

        populateTable(allEmployees);
    }

    private void populateTable(ArrayList<Employee> list) {
        tableModel.setRowCount(0);
        ArrayList<Employee> sorted = new ArrayList<>(list);
        sorted.sort(Comparator.comparingInt(Employee::getId));
        for (Employee emp : sorted) {
            Object[] row = {
                emp.getId(),
                emp.getName(),
                emp.getAge(),
                emp.getDepartment(),
                emp.getPosition(),
                emp.getEmployeeType(),
                String.format("%.2f", emp.getSalary())
            };
            tableModel.addRow(row);
        }
    }

    private void handleSearch() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            populateTable(employeeManager.getAllEmployees());
            return;
        }

        ArrayList<Employee> results = new ArrayList<>();
        try {
            int id = Integer.parseInt(query);
            Employee found = employeeManager.searchById(id);
            if (found != null) {
                results.add(found);
            }
        } catch (NumberFormatException ex) {
            results = employeeManager.searchByName(query);
        }

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No matching employee found.", "Search", JOptionPane.INFORMATION_MESSAGE);
        }
        populateTable(results);
    }

    private void handleEditSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int empId = (int) tableModel.getValueAt(selectedRow, 0);
        Employee emp = employeeManager.searchById(empId);
        if (emp != null) {
            employeeFormPanel.prepareForEdit(emp);
            cardLayout.show(contentPanel, "ADD_EMP");
        }
    }

    private void handleDeleteSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int empId = (int) tableModel.getValueAt(selectedRow, 0);
        String empName = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete " + empName + " (ID: " + empId + ")?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (employeeManager.deleteEmployee(empId)) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
                refreshDashboardData();
            }
        }
    }

    private JButton createNavButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(15, y, 180, 38);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(Color.decode("#1E293B"));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMargin(new Insets(0, 15, 0, 10));
        btn.addActionListener(this);
        return btn;
    }

    private void toggleSidebar() {
        isSidebarExpanded = !isSidebarExpanded;

        if (isSidebarExpanded) {
            sidebarPanel.setPreferredSize(new Dimension(210, 680));
            titleLabel.setVisible(true);
            updateNavButton(dashboardBtn, "Dashboard", 180);
            updateNavButton(addEmployeeBtn, "Add Employee", 180);
            updateNavButton(departmentsBtn, "Departments", 180);
            updateNavButton(logoutBtn, "Logout", 180);
        } else {
            sidebarPanel.setPreferredSize(new Dimension(60, 680));
            titleLabel.setVisible(false);
            updateNavButton(dashboardBtn, "D", 36);
            updateNavButton(addEmployeeBtn, "+", 36);
            updateNavButton(departmentsBtn, "Dp", 36);
            updateNavButton(logoutBtn, "X", 36);
        }

        revalidate();
        repaint();
    }

    private void updateNavButton(JButton btn, String text, int width) {
        btn.setText(text);
        btn.setBounds(12, btn.getY(), width, 38);
        btn.setHorizontalAlignment(isSidebarExpanded ? SwingConstants.LEFT : SwingConstants.CENTER);
        btn.setMargin(isSidebarExpanded ? new Insets(0, 15, 0, 10) : new Insets(0, 0, 0, 0));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == toggleSidebarBtn) {
            toggleSidebar();
        } else if (e.getSource() == dashboardBtn) {
            refreshDashboardData();
            cardLayout.show(contentPanel, "DASHBOARD");
        } else if (e.getSource() == addEmployeeBtn || e.getSource() == quickAddBtn) {
            employeeFormPanel.prepareForAdd();
            cardLayout.show(contentPanel, "ADD_EMP");
        } else if (e.getSource() == editEmpBtn) {
            handleEditSelectedEmployee();
        } else if (e.getSource() == departmentsBtn) {
            departmentManagementPage.refreshTable();
            cardLayout.show(contentPanel, "DEPARTMENTS");
        } else if (e.getSource() == searchBtn) {
            handleSearch();
        } else if (e.getSource() == resetBtn) {
            searchField.setText("");
            deptFilterCombo.setSelectedIndex(0);
            refreshDashboardData();
        } else if (e.getSource() == deptFilterCombo) {
            String selectedDept = (String) deptFilterCombo.getSelectedItem();
            if (selectedDept == null || selectedDept.equals("All Departments")) {
                populateTable(employeeManager.getAllEmployees());
            } else {
                populateTable(employeeManager.filterByDepartment(selectedDept));
            }
        } else if (e.getSource() == deleteEmpBtn) {
            handleDeleteSelectedEmployee();
        } else if (e.getSource() == logoutBtn) {
            this.dispose();
            new LoginPage(employeeManager, departmentManager);
        }
    }
}