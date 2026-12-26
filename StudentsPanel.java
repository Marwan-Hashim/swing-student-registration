import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        //THAT IS A BETTER WAY TO ORGANIZE THE DATA(I also changed them)
        Object[][] sampleStudents = {
                {"1", "Abdallah Mohamed", "23", "abdallah.m@university.edu", "01012345678"},
                {"2", "Salma Ibrahim", "21", "salma.i@university.edu", "01123456789"},
                {"3", "Omar Adel", "22", "omar.adel@university.edu", "01234567890"},
                {"4", "Mariam Hassan", "20", "mariam.h@university.edu", "01511223344"},
                {"5", "Youssef Tarek", "22", "youssef.t@university.edu", "01022334455"},
                {"6", "Nour El-Din", "24", "nour.d@university.edu", "01133445566"},
                {"7", "Aya Khaled", "19", "aya.khaled@university.edu", "01244556677"},
                {"8", "Karim Fouad", "21", "karim.f@university.edu", "01055667788"},
                {"9", "Menna Samir", "20", "menna.s@university.edu", "01566778899"},
                {"10", "Ahmed Mostafa", "23", "ahmed.m@university.edu", "01177889900"}
        };
        for (Object[] student : sampleStudents) {
            model.addRow(student);
        }
        // ================== Add New ==================
        addNewButton.addActionListener(e -> {
            JTextField name = new JTextField();
            JTextField age = new JTextField();
            JTextField email = new JTextField();
            JTextField phone = new JTextField();
            Object[] fields = {"Name:", name, "Age:", age, "Email:", email, "Phone:", phone};

            if (JOptionPane.showConfirmDialog(this, fields, "Add New", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                String n = name.getText().trim();
                String a = age.getText().trim();
                String em = email.getText().trim();
                String ph = phone.getText().trim();

                // Require non-empty input in every cell
                if (n.isEmpty() || a.isEmpty() || em.isEmpty() || ph.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields.");
                    return;
                }

                // Reject if an existing row already has the exact same data in all fields
                for (int i = 0; i < model.getRowCount(); i++) {
                    String existingEmail = String.valueOf(model.getValueAt(i, 3)).trim();
                    String existingPhone = String.valueOf(model.getValueAt(i, 4)).trim();

                    if (existingEmail.equalsIgnoreCase(em) || existingPhone.equals(ph)) {
                        JOptionPane.showMessageDialog(this, "A student with the exact same Email or phone already exists.");
                        return;
                    }
                }

                // Generate next ID from the highest numeric ID in the table
                int maxId = 0;
                for (int i = 0; i < model.getRowCount(); i++) {
                    try {
                        int id = Integer.parseInt(String.valueOf(model.getValueAt(i, 0)).trim());
                        if (id > maxId) {
                            maxId = id;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }

                model.addRow(new Object[]{String.valueOf(maxId + 1), n, a, em, ph});
            }
        });

        // ================== Edit ==================
        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please choose a Record to Edit.");
                return;
            }

            JTextField name = new JTextField(model.getValueAt(row, 1).toString());
            JTextField age = new JTextField(model.getValueAt(row, 2).toString());
            JTextField email = new JTextField(model.getValueAt(row, 3).toString());
            JTextField phone = new JTextField(model.getValueAt(row, 4).toString());
            Object[] fields = {"Name:", name, "Age:", age, "Email:", email, "Phone:", phone};

            if (JOptionPane.showConfirmDialog(this, fields, "Edit", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                String n = name.getText().trim();
                String a = age.getText().trim();
                String em = email.getText().trim();
                String ph = phone.getText().trim();

                // Require non-empty input in every cell
                if (n.isEmpty() || a.isEmpty() || em.isEmpty() || ph.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields.");
                    return;
                }

                model.setValueAt(n, row, 1);
                model.setValueAt(a, row, 2);
                model.setValueAt(em, row, 3);
                model.setValueAt(ph, row, 4);
            }
        });
        // ================== Delete ==================
        deleteButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please choose a Record to Delete.");
                return;
            }

            if (JOptionPane.showConfirmDialog(this, "Delete?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                model.removeRow(row);
                // Re-index IDs sequentially after deletion
                for (int i = 0; i < model.getRowCount(); i++) {
                    model.setValueAt(String.valueOf(i + 1), i, 0);
                }
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}




