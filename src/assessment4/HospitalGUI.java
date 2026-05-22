package assessment4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class HospitalGUI extends JFrame {

    private Management management;

    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField diseaseField;
    private JTextField scoreField;
    private JTextField doctorField;

    private JTextField searchField;

    private JTable table;
    private DefaultTableModel model;

    public HospitalGUI() {

        management = new Management();

        setTitle("Hospital Patient Management System");

        setSize(1200, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(20, 20));

        // =========================
        // TOP PANEL
        // =========================

        JPanel topPanel = new JPanel();

        topPanel.setLayout(new GridLayout(6, 2, 10, 10));

        topPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        topPanel.add(new JLabel("ID"));
        idField = new JTextField();
        topPanel.add(idField);

        topPanel.add(new JLabel("Name"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Age"));
        ageField = new JTextField();
        topPanel.add(ageField);

        topPanel.add(new JLabel("Disease"));
        diseaseField = new JTextField();
        topPanel.add(diseaseField);

        topPanel.add(new JLabel("Health Score"));
        scoreField = new JTextField();
        topPanel.add(scoreField);

        topPanel.add(new JLabel("Doctor"));
        doctorField = new JTextField();
        topPanel.add(doctorField);

        add(topPanel, BorderLayout.NORTH);

        // =========================
        // TABLE
        // =========================

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Disease");
        model.addColumn("Score");
        model.addColumn("Doctor");
        model.addColumn("Status");

        table = new JTable(model);

        table.setRowHeight(25);

        // =========================
        // CLICK ROW TO POPULATE FORM
        // =========================

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int selectedRow = table.getSelectedRow();

                idField.setText(
                        model.getValueAt(selectedRow, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(selectedRow, 1).toString()
                );

                ageField.setText(
                        model.getValueAt(selectedRow, 2).toString()
                );

                diseaseField.setText(
                        model.getValueAt(selectedRow, 3).toString()
                );

                scoreField.setText(
                        model.getValueAt(selectedRow, 4).toString()
                );

                doctorField.setText(
                        model.getValueAt(selectedRow, 5).toString()
                );
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        // =========================
        // SEARCH PANEL
        // =========================

        JPanel centerPanel = new JPanel(
                new BorderLayout()
        );

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");

        JButton showAllButton = new JButton("Show All");

        searchPanel.add(new JLabel("Global Search"));

        searchPanel.add(searchField);

        searchPanel.add(searchButton);

        searchPanel.add(showAllButton);

        centerPanel.add(searchPanel, BorderLayout.NORTH);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // =========================
        // BUTTON PANEL
        // =========================

        JPanel buttonPanel = new JPanel();

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        JButton addButton = new JButton("Add Patient");

        JButton deleteButton = new JButton("Delete");

        JButton updateButton = new JButton("Update");

        JButton sortButton = new JButton("Sort");

        JButton saveButton = new JButton("Save");

        JButton loadButton = new JButton("Load");

        JButton clearButton = new JButton("Clear Form");

        buttonPanel.add(addButton);

        buttonPanel.add(deleteButton);

        buttonPanel.add(updateButton);

        buttonPanel.add(sortButton);

        buttonPanel.add(saveButton);

        buttonPanel.add(loadButton);

        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // =========================
        // ADD BUTTON
        // =========================

        addButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                String name = nameField.getText();

                int age = Integer.parseInt(ageField.getText());

                String disease = diseaseField.getText();

                int score = Integer.parseInt(scoreField.getText());

                String doctor = doctorField.getText();

                Patient p = new Patient(
                        id,
                        name,
                        age,
                        disease,
                        score,
                        doctor
                );

                if (management.searchPatient(id) != null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "ID Already Exists"
                    );

                } else {

                    management.addPatient(p);

                    clearForm();

                    refreshTable();

                    JOptionPane.showMessageDialog(
                            this,
                            "Patient Added Successfully"
                    );
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input"
                );
            }
        });

        // =========================
        // DELETE BUTTON
        // =========================

        deleteButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                management.deletePatient(id);

                clearForm();

                refreshTable();

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Deleted"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter Valid ID"
                );
            }
        });

        // =========================
        // UPDATE BUTTON
        // =========================

        updateButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                String name = nameField.getText();

                int age = Integer.parseInt(ageField.getText());

                String disease = diseaseField.getText();

                int score = Integer.parseInt(scoreField.getText());

                String doctor = doctorField.getText();

                management.updatePatient(
                        id,
                        name,
                        age,
                        disease,
                        score,
                        doctor
                );

                clearForm();

                refreshTable();

                JOptionPane.showMessageDialog(
                        this,
                        "Patient Updated Successfully"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input"
                );
            }
        });

        // =========================
        // SORT BUTTON
        // =========================

        sortButton.addActionListener(e -> {

            Algorithms.bubbleSort(
                    management.getPatients()
            );

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Patients Sorted by Name"
            );
        });

        // =========================
        // SAVE BUTTON
        // =========================

        saveButton.addActionListener(e -> {

            FileHandler.savePatients(
                    management.getPatients()
            );

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Saved Successfully"
            );
        });

        // =========================
        // LOAD BUTTON
        // =========================

        loadButton.addActionListener(e -> {

            management.getPatients().clear();

            management.getPatients().addAll(
                    FileHandler.loadPatients()
            );

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Loaded Successfully"
            );
        });

        // =========================
        // GLOBAL SEARCH
        // =========================

        searchButton.addActionListener(e -> {

            String keyword = searchField.getText();

            model.setRowCount(0);

            ArrayList<Patient> results =
                    Algorithms.linearSearch(
                            management.getPatients(),
                            keyword
                    );

            if (results.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No Matching Record Found"
                );

            } else {

                for (Patient p : results) {

                    model.addRow(new Object[] {

                            p.getId(),
                            p.getName(),
                            p.getAge(),
                            p.getDisease(),
                            p.getHealthScore(),
                            p.getDoctor(),
                            p.getStatus()
                    });
                }
            }
        });

        // =========================
        // SHOW ALL BUTTON
        // =========================

        showAllButton.addActionListener(e -> {

            refreshTable();

            searchField.setText("");
        });

        // =========================
        // CLEAR FORM BUTTON
        // =========================

        clearButton.addActionListener(e -> {

            clearForm();

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Form Cleared"
            );
        });
    }

    // =========================
    // CLEAR FORM
    // =========================

    public void clearForm() {

        idField.setText("");

        nameField.setText("");

        ageField.setText("");

        diseaseField.setText("");

        scoreField.setText("");

        doctorField.setText("");

        table.clearSelection();
    }

    // =========================
    // REFRESH TABLE
    // =========================

    public void refreshTable() {

        model.setRowCount(0);

        for (Patient p : management.getPatients()) {

            model.addRow(new Object[] {

                    p.getId(),
                    p.getName(),
                    p.getAge(),
                    p.getDisease(),
                    p.getHealthScore(),
                    p.getDoctor(),
                    p.getStatus()
            });
        }
    }
}