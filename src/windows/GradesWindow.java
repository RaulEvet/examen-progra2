package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTextField;
import ui.themes.BaseTheme;
import ui.components.MyTable;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        MyPanel formPanel = new MyPanel(baseTheme, 10, new GridLayout(2, 3, 10, 10));
        panel.add(formPanel, BorderLayout.SOUTH);

        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        MyTextField gradeField = new MyTextField("Nota", baseTheme);
        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);

        formPanel.add(subjectField);
        formPanel.add(gradeField);
        formPanel.add(addButton);
        formPanel.add(deleteButton);

        addButton.addActionListener((event) -> {
            String subject = subjectField.getText().trim();
            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La materia no puede estar vacía.");
                return;
            }
            int grade;
            try {
                grade = Integer.parseInt(gradeField.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "La nota debe ser un número entero.");
                return;
            }
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 100.");
                return;
            }
            table.addRow(new Object[] { subject, grade });
            subjectField.setText("");
            gradeField.setText("");
        });

        deleteButton.addActionListener((event) -> {
            if (table.removeSelectedRow()) {
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.");
            }
        });

        setVisible(true);
    }
}
