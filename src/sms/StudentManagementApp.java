package sms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentManagementApp extends JFrame {

    private JTextField nameField, courseField;
    private JTable table;
    private DefaultTableModel model;
    private StudentDAO dao;

    public StudentManagementApp() throws Exception {
        dao = new StudentDAO();

        setTitle("Student Management System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        nameField = new JTextField(10);
        courseField = new JTextField(10);

        JButton addBtn = new JButton("Add Student");
        JButton deleteBtn = new JButton("Delete Selected");

        addBtn.addActionListener(e -> addStudent());
        deleteBtn.addActionListener(e -> deleteStudent());

        JPanel top = new JPanel();
        top.add(new JLabel("Name:"));
        top.add(nameField);
        top.add(new JLabel("Course:"));
        top.add(courseField);
        top.add(addBtn);
        top.add(deleteBtn);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Course"}, 0);
        table = new JTable(model);

        loadStudents();

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadStudents() {
        try {
            model.setRowCount(0);
            ArrayList<Student> students = dao.getAllStudents();
            for (Student s : students) {
                model.addRow(new Object[]{
                        s.getId(), s.getName(), s.getCourse()
                });
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void addStudent() {
        try {
            dao.addStudent(new Student(
                    nameField.getText(),
                    courseField.getText()));
            loadStudents();
            nameField.setText("");
            courseField.setText("");
        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        try {
            int id = (int) model.getValueAt(row, 0);
            dao.deleteStudent(id);
            loadStudents();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }

    public static void main(String[] args) throws Exception {
        new StudentManagementApp().setVisible(true);
    }
}
