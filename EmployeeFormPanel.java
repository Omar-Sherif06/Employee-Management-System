package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EmployeeFormPanel extends JPanel implements ActionListener {
    private EmployeeManager employeeManager;
    private Runnable onSaveSuccess;

    private JLabel headerLabel;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JComboBox<String> deptCombo;
    private JTextField positionField;
    private JComboBox<String> typeCombo;

    // Dynamic Salary Fields
    private JLabel field1Label; // Basic Salary OR Hourly Rate
    private JTextField field1Input;
    private JLabel field2Label; // Monthly Bonus OR Hours Worked
    private JTextField field2Input;

    private JButton saveBtn;
    private JButton clearBtn;
    private JButton backBtn;

    // Tracks whether we are adding (null) or updating an existing employee's ID
    private Integer editingOldId = null;

    public EmployeeFormPanel(EmployeeManager employeeManager, Runnable onSaveSuccess) {
        this.employeeManager = employeeManager;
        this.onSaveSuccess = onSaveSuccess;

        setLayout(null);
        setBackground(Color.decode("#F1F5F9"));

        headerLabel = new JLabel("Add New Employee");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setForeground(Color.decode("#0F172A"));
        headerLabel.setBounds(25, 20, 350, 30);
        add(headerLabel);

        // White Form Card
        JPanel formCard = new JPanel(null);
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(Color.decode("#CBD5E1")));
        formCard.setBounds(25, 68, 820, 460);
        add(formCard);

        // Row 1: Employee ID, Full Name, Age
        addFieldLabel(formCard, "Employee ID", 30, 25);
        idField = addTextField(formCard, 30, 50, 180);

        addFieldLabel(formCard, "Full Name", 240, 25);
        nameField = addTextField(formCard, 240, 50, 360);

        addFieldLabel(formCard, "Age", 630, 25);
        ageField = addTextField(formCard, 630, 50, 150);

        // Row 2: Department, Position, Employee Type
        addFieldLabel(formCard, "Department", 30, 105);
        deptCombo = new JComboBox<>();
        deptCombo.setBounds(30, 130, 230, 32);
        deptCombo.setBackground(Color.WHITE);
        formCard.add(deptCombo);

        addFieldLabel(formCard, "Position", 290, 105);
        positionField = addTextField(formCard, 290, 130, 260);

        addFieldLabel(formCard, "Employee Type", 580, 105);
        typeCombo = new JComboBox<>(new String[]{"Full-Time", "Part-Time"});
        typeCombo.setBounds(580, 130, 200, 32);
        typeCombo.setBackground(Color.WHITE);
        typeCombo.addActionListener(this);
        formCard.add(typeCombo);

        // Divider + Salary Section
        JSeparator separator = new JSeparator();
        separator.setBounds(30, 190, 750, 2);
        formCard.add(separator);

        JLabel salaryTitle = new JLabel("Salary Information");
        salaryTitle.setFont(new Font("Arial", Font.BOLD, 15));
        salaryTitle.setForeground(Color.decode("#0F172A"));
        salaryTitle.setBounds(30, 205, 250, 24);
        formCard.add(salaryTitle);

        field1Label = addFieldLabel(formCard, "Basic Salary (EGP)", 30, 245);
        field1Input = addTextField(formCard, 30, 270, 340);

        field2Label = addFieldLabel(formCard, "Monthly Bonus (EGP)", 410, 245);
        field2Input = addTextField(formCard, 410, 270, 340);

        // Action Buttons
        saveBtn = new JButton("Save Employee");
        saveBtn.setBounds(30, 355, 160, 38);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 13));
        saveBtn.setBackground(Color.decode("#1D4ED8"));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.addActionListener(this);
        formCard.add(saveBtn);

        clearBtn = new JButton("Clear Form");
        clearBtn.setBounds(205, 355, 130, 38);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 13));
        clearBtn.setBackground(Color.decode("#E2E8F0"));
        clearBtn.setForeground(Color.decode("#1E293B"));
        clearBtn.setFocusPainted(false);
        clearBtn.addActionListener(this);
        formCard.add(clearBtn);

        backBtn = new JButton("Cancel");
        backBtn.setBounds(350, 355, 110, 38);
        backBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(Color.decode("#475569"));
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(this);
        formCard.add(backBtn);

        refreshDepartments();
    }

    public void refreshDepartments() {
        deptCombo.removeAllItems();
        for (Departments dept : DepartmentManager.getAllDepartments()) {
            deptCombo.addItem(dept.getName());
        }
    }

    // Call this when clicking "Add Employee" to reset into Add mode
    public void prepareForAdd() {
        editingOldId = null;
        headerLabel.setText("Add New Employee");
        saveBtn.setText("Save Employee");
        refreshDepartments();
        clearFields();
    }

    // Call this when selecting a row in the table and clicking "Edit"
    public void prepareForEdit(Employee emp) {
        editingOldId = emp.getId();
        headerLabel.setText("Update Employee (ID: " + emp.getId() + ")");
        saveBtn.setText("Update Employee");
        refreshDepartments();

        idField.setText(String.valueOf(emp.getId()));
        nameField.setText(emp.getName());
        ageField.setText(String.valueOf(emp.getAge()));
        deptCombo.setSelectedItem(emp.getDepartment());
        positionField.setText(emp.getPosition());

        if (emp instanceof Fulltime) {
            Fulltime ft = (Fulltime) emp;
            typeCombo.setSelectedItem("Full-Time");
            updateSalaryLabels();
            field1Input.setText(String.valueOf(ft.getBasicSalary()));
            field2Input.setText(String.valueOf(ft.getBonus()));
        } else if (emp instanceof Parttime) {
            Parttime pt = (Parttime) emp;
            typeCombo.setSelectedItem("Part-Time");
            updateSalaryLabels();
            field1Input.setText(String.valueOf(pt.getRate()));
            field2Input.setText(String.valueOf(pt.getHours()));
        }
    }

    private void updateSalaryLabels() {
        String selectedType = (String) typeCombo.getSelectedItem();
        if ("Full-Time".equals(selectedType)) {
            field1Label.setText("Basic Salary (EGP)");
            field2Label.setText("Monthly Bonus (EGP)");
            field1Input.setText("");
            field2Input.setText("");
        } else {
            field1Label.setText("Hourly Rate (EGP)");
            field2Label.setText("Hours Worked");
            field1Input.setText("");
            field2Input.setText("");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        positionField.setText("");
        typeCombo.setSelectedIndex(0);
        updateSalaryLabels();
        field1Input.setText("");
        field2Input.setText("");
    }

    private void handleSave() {
        String idStr = idField.getText().trim();
        String name = nameField.getText().trim();
        String ageStr = ageField.getText().trim();
        String dept = (String) deptCombo.getSelectedItem();
        String pos = positionField.getText().trim();
        String type = (String) typeCombo.getSelectedItem();
        String val1Str = field1Input.getText().trim();
        String val2Str = field2Input.getText().trim();

        if (idStr.isEmpty() || name.isEmpty() || ageStr.isEmpty() || dept == null || pos.isEmpty() || val1Str.isEmpty() || val2Str.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id, age;
        double val1, val2;
        try {
            id = Integer.parseInt(idStr);
            age = Integer.parseInt(ageStr);
            val1 = Double.parseDouble(val1Str);
            val2 = Double.parseDouble(val2Str);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID and Age must be integers; salary fields must be numbers.", "Invalid Number", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (id < 1 || age < 1 || val1 < 0 || val2 < 0) {
            JOptionPane.showMessageDialog(this, "ID and Age must be positive; salary values cannot be negative.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Employee emp;
        if ("Full-Time".equals(type)) {
            // Note parameter order in Fulltime constructor: (id, name, age, dept, pos, bonus, basicSalary)
            emp = new Fulltime(id, name, age, dept, pos, val2, val1);
        } else {
            // Parttime constructor: (id, name, age, dept, pos, hours, rate)
            emp = new Parttime(id, name, age, dept, pos, val2, val1);
        }

        if (editingOldId == null) {
            if (employeeManager.addEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                clearFields();
                if (onSaveSuccess != null) onSaveSuccess.run();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add employee. Check that Employee ID is unique.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            if (employeeManager.updateEmployee(editingOldId, emp)) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully!");
                editingOldId = null;
                clearFields();
                if (onSaveSuccess != null) onSaveSuccess.run();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update employee. Check that the new ID is not already taken.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JLabel addFieldLabel(JPanel parent, String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setForeground(Color.decode("#1E293B"));
        lbl.setBounds(x, y, 220, 20);
        parent.add(lbl);
        return lbl;
    }

    private JTextField addTextField(JPanel parent, int x, int y, int width) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Arial", Font.PLAIN, 13));
        tf.setBounds(x, y, width, 32);
        parent.add(tf);
        return tf;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == typeCombo) {
            updateSalaryLabels();
        } else if (e.getSource() == saveBtn) {
            handleSave();
        } else if (e.getSource() == clearBtn) {
            clearFields();
        } else if (e.getSource() == backBtn) {
            if (onSaveSuccess != null) onSaveSuccess.run();
        }
    }
}