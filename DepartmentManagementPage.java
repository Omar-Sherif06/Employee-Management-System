package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;

public class DepartmentManagementPage extends JPanel implements ActionListener {
    private DepartmentManager departmentManager;
    private EmployeeManager employeeManager;
    private Runnable onDataChanged;

    private JTextField idField;
    private JTextField nameField;
    private JButton addBtn;
    private JButton updateBtn;
    private JButton clearBtn;
    private JButton deleteBtn;

    private JTable deptTable;
    private DefaultTableModel tableModel;
    private Integer selectedOldId = null;

    public DepartmentManagementPage(DepartmentManager departmentManager, EmployeeManager employeeManager, Runnable onDataChanged) {
        this.departmentManager = departmentManager;
        this.employeeManager = employeeManager;
        this.onDataChanged = onDataChanged;

        setLayout(null);
        setBackground(Color.decode("#F1F5F9"));

        // Top Header
        JLabel headerLabel = new JLabel("Department Management");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setForeground(Color.decode("#0F172A"));
        headerLabel.setBounds(25, 20, 350, 30);
        add(headerLabel);

        // Left Card: Add / Update Department Form
        JPanel formCard = new JPanel(null);
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(Color.decode("#CBD5E1")));
        formCard.setBounds(25, 68, 310, 445);
        add(formCard);

        JLabel formTitle = new JLabel("Department Details");
        formTitle.setFont(new Font("Arial", Font.BOLD, 16));
        formTitle.setForeground(Color.decode("#0F172A"));
        formTitle.setBounds(20, 18, 220, 24);
        formCard.add(formTitle);

        JLabel idLabel = new JLabel("Department ID");
        idLabel.setFont(new Font("Arial", Font.BOLD, 12));
        idLabel.setForeground(Color.decode("#1E293B"));
        idLabel.setBounds(20, 60, 200, 20);
        formCard.add(idLabel);

        idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 13));
        idField.setBounds(20, 84, 270, 32);
        formCard.add(idField);

        JLabel nameLabel = new JLabel("Department Name");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        nameLabel.setForeground(Color.decode("#1E293B"));
        nameLabel.setBounds(20, 132, 200, 20);
        formCard.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 13));
        nameField.setBounds(20, 156, 270, 32);
        formCard.add(nameField);

        addBtn = new JButton("Add Department");
        addBtn.setBounds(20, 215, 270, 36);
        addBtn.setFont(new Font("Arial", Font.BOLD, 13));
        addBtn.setBackground(Color.decode("#1D4ED8"));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.addActionListener(this);
        formCard.add(addBtn);

        updateBtn = new JButton("Update Selected");
        updateBtn.setBounds(20, 262, 270, 36);
        updateBtn.setFont(new Font("Arial", Font.BOLD, 13));
        updateBtn.setBackground(Color.decode("#0284C7"));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);
        updateBtn.addActionListener(this);
        formCard.add(updateBtn);

        clearBtn = new JButton("Clear Form");
        clearBtn.setBounds(20, 309, 270, 34);
        clearBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        clearBtn.setBackground(Color.decode("#E2E8F0"));
        clearBtn.setForeground(Color.decode("#1E293B"));
        clearBtn.setFocusPainted(false);
        clearBtn.addActionListener(this);
        formCard.add(clearBtn);

        JLabel hintLabel = new JLabel("<html><i>Tip: Click any row on the right to load it for editing or deletion.</i></html>");
        hintLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        hintLabel.setForeground(Color.decode("#64748B"));
        hintLabel.setBounds(20, 370, 270, 40);
        formCard.add(hintLabel);

        // Right Card: Departments Table
        JPanel tableCard = new JPanel(null);
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createLineBorder(Color.decode("#CBD5E1")));
        tableCard.setBounds(355, 68, 510, 445);
        add(tableCard);

        JLabel tableTitle = new JLabel("Existing Departments");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 16));
        tableTitle.setForeground(Color.decode("#0F172A"));
        tableTitle.setBounds(18, 18, 220, 24);
        tableCard.add(tableTitle);

        deleteBtn = new JButton("Delete Selected");
        deleteBtn.setBounds(352, 15, 140, 30);
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 12));
        deleteBtn.setBackground(Color.decode("#DC2626"));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.addActionListener(this);
        tableCard.add(deleteBtn);

        String[] columns = {"ID", "Department Name", "Employees"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        deptTable = new JTable(tableModel);
        deptTable.setRowHeight(28);
        deptTable.setFont(new Font("Arial", Font.PLAIN, 12));
        deptTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        deptTable.getTableHeader().setBackground(Color.decode("#E2E8F0"));
        deptTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Compact ID and Employee Count columns
        deptTable.getColumnModel().getColumn(0).setPreferredWidth(55);
        deptTable.getColumnModel().getColumn(0).setMaxWidth(70);
        deptTable.getColumnModel().getColumn(2).setPreferredWidth(90);
        deptTable.getColumnModel().getColumn(2).setMaxWidth(110);

        // Populate form fields when user clicks a row
        deptTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = deptTable.getSelectedRow();
                if (row != -1) {
                    selectedOldId = (int) tableModel.getValueAt(row, 0);
                    idField.setText(String.valueOf(selectedOldId));
                    nameField.setText((String) tableModel.getValueAt(row, 1));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(deptTable);
        scrollPane.setBounds(18, 58, 474, 368);
        tableCard.add(scrollPane);

        refreshTable();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        ArrayList<Departments> list = new ArrayList<>(DepartmentManager.getAllDepartments());
        list.sort(Comparator.comparingInt(Departments::getId));
        for (Departments dept : list) {
            int empCount = employeeManager.filterByDepartment(dept.getName()).size();
            tableModel.addRow(new Object[]{dept.getId(), dept.getName(), empCount});
        }
    }

    private void clearForm() {
        selectedOldId = null;
        idField.setText("");
        nameField.setText("");
        deptTable.clearSelection();
    }

    private void handleAdd() {
        String idStr = idField.getText().trim();
        String name = nameField.getText().trim();

        if (idStr.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both Department ID and Name are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Department ID must be a valid integer.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Departments newDept = new Departments(id, name);
        if (departmentManager.addDepartment(newDept)) {
            JOptionPane.showMessageDialog(this, "Department added successfully!");
            clearForm();
            refreshTable();
            if (onDataChanged != null) onDataChanged.run();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add department. Ensure ID is positive and both ID and Name are unique.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdate() {
        if (selectedOldId == null) {
            JOptionPane.showMessageDialog(this, "Select a department from the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String idStr = idField.getText().trim();
        String name = nameField.getText().trim();

        if (idStr.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both Department ID and Name are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int newId;
        try {
            newId = Integer.parseInt(idStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Department ID must be a valid integer.", "Invalid ID", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Departments updatedDept = new Departments(newId, name);
        // Passes employeeManager.getAllEmployees() so existing employees in this department automatically update their department name
        if (departmentManager.updateDepartment(selectedOldId, updatedDept, employeeManager.getAllEmployees())) {
            JOptionPane.showMessageDialog(this, "Department updated successfully!");
            clearForm();
            refreshTable();
            if (onDataChanged != null) onDataChanged.run();
        } else {
            JOptionPane.showMessageDialog(this, "Update failed. Check that the new ID and Name do not conflict with another department.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        int row = deptTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a department from the table to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int deptId = (int) tableModel.getValueAt(row, 0);
        String deptName = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete department \"" + deptName + "\"?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (departmentManager.deleteDepartment(deptId, employeeManager.getAllEmployees())) {
                JOptionPane.showMessageDialog(this, "Department deleted successfully.");
                clearForm();
                refreshTable();
                if (onDataChanged != null) onDataChanged.run();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Cannot delete \"" + deptName + "\" because employees are still assigned to it.\nReassign or remove those employees first.",
                    "Department In Use",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            handleAdd();
        } else if (e.getSource() == updateBtn) {
            handleUpdate();
        } else if (e.getSource() == clearBtn) {
            clearForm();
        } else if (e.getSource() == deleteBtn) {
            handleDelete();
        }
    }
}