
package ui;

// Student ID: 232-35-088

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Complaint;
import service.ComplaintService;

public class ComplaintManagementGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtDepartment;
    private JTextField txtCategory;
    private JTextField txtDescription;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable complaintTable;
    private DefaultTableModel tableModel;

    private ComplaintService complaintService;

    public ComplaintManagementGUI() {

        complaintService = new ComplaintService();

        setTitle("Complaint Management System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "COMPLAINT MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(
                new GridLayout(6, 2, 10, 15)
        );

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Complaint Information")
        );

        formPanel.add(new JLabel("Complaint ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Department:"));
        txtDepartment = new JTextField();
        formPanel.add(txtDepartment);

        formPanel.add(new JLabel("Category:"));
        txtCategory = new JTextField();
        formPanel.add(txtCategory);

        formPanel.add(new JLabel("Description:"));
        txtDescription = new JTextField();
        formPanel.add(txtDescription);

        String[] columns = {
                "Complaint ID",
                "Name",
                "Email",
                "Department",
                "Category",
                "Description"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        complaintTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(complaintTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Complaint Records")
        );

        JPanel centerPanel = new JPanel(
                new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 5, 10, 10)
        );

        btnAdd = new JButton("Add Complaint");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Add action listeners to buttons

        btnAdd.addActionListener(e -> {
            if (e.getSource() == btnAdd) {
                addComplaint();
            }
        });

        btnSearch.addActionListener(e -> {
            if (e.getSource() == btnSearch) {
                searchComplaint();
            }
        });

        btnUpdate.addActionListener(e -> {
            if (e.getSource() == btnUpdate) {
                updateComplaint();
            }
        });

        btnDelete.addActionListener(e -> {
            if (e.getSource() == btnDelete) {
                deleteComplaint();
            }
        });

        btnClear.addActionListener(e -> {
            if (e.getSource() == btnClear) {
                clearFields();
            }
        });

        // Load selected complaint from table

        complaintTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedComplaint();
            }
        });

        setVisible(true);
    }

    // Add a new complaint
    private void addComplaint() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String department = txtDepartment.getText().trim();
        String category = txtCategory.getText().trim();
        String description = txtDescription.getText().trim();

        Complaint complaint = new Complaint(
                id, name, email, department, category, description
        );

        boolean added = complaintService.addComplaint(complaint);

        if (added) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint added successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint ID already exists!"
            );
        }
    }

    // Search complaint by ID
    private void searchComplaint() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Complaint ID."
            );

            return;
        }

        Complaint complaint = complaintService.searchComplaint(id);

        if (complaint != null) {

            txtName.setText(complaint.getName());
            txtEmail.setText(complaint.getEmail());
            txtDepartment.setText(complaint.getDepartment());
            txtCategory.setText(complaint.getCategory());
            txtDescription.setText(complaint.getDescription());

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint found successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint not found!"
            );
        }
    }

    // Update an existing complaint
    private void updateComplaint() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String department = txtDepartment.getText().trim();
        String category = txtCategory.getText().trim();
        String description = txtDescription.getText().trim();

        boolean updated = complaintService.updateComplaint(
                id, name, email, department, category, description
        );

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint updated successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint not found!"
            );
        }
    }

    // Delete a complaint
    private void deleteComplaint() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Complaint ID."
            );

            return;
        }

        Complaint complaint = complaintService.searchComplaint(id);

        if (complaint == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint not found!"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this complaint?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            complaintService.deleteComplaint(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint deleted successfully!"
            );

            clearFields();
        }
    }

    // Clear all input fields
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtDepartment.setText("");
        txtCategory.setText("");
        txtDescription.setText("");

        complaintTable.clearSelection();
    }

    // Validate all input fields
    private boolean validateFields() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String department = txtDepartment.getText().trim();
        String category = txtCategory.getText().trim();
        String description = txtDescription.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
                email.isEmpty() || department.isEmpty() ||
                category.isEmpty() || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return false;
        }

        return true;
    }

    // Refresh the complaint table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Complaint c : complaintService.getAllComplaints()) {

            Object[] row = {
                    c.getComplaintId(),
                    c.getName(),
                    c.getEmail(),
                    c.getDepartment(),
                    c.getCategory(),
                    c.getDescription()
            };

            tableModel.addRow(row);
        }
    }

    // Load selected complaint into input fields
    private void loadSelectedComplaint() {

        int selectedRow = complaintTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtId.setText(
                    tableModel.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                    tableModel.getValueAt(selectedRow, 1).toString()
            );

            txtEmail.setText(
                    tableModel.getValueAt(selectedRow, 2).toString()
            );

            txtDepartment.setText(
                    tableModel.getValueAt(selectedRow, 3).toString()
            );

            txtCategory.setText(
                    tableModel.getValueAt(selectedRow, 4).toString()
            );

            txtDescription.setText(
                    tableModel.getValueAt(selectedRow, 5).toString()
            );
        }
    }
}

