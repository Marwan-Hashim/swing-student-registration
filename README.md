# Student Registration — Java Swing CRUD Quiz

A Java Swing application built on an IntelliJ Swing Designer GUI.
The quiz required implementing the logic for three pre-existing buttons:
Add New, Edit, Delete — operating on a JTable of students.

## What I Implemented

- **Add New**: opens a form, validates all fields non-empty, rejects duplicate
  email or phone, auto-generates next numeric ID, appends the row.
- **Edit**: requires a selected row, pre-filled form, validates, updates the row.
- **Delete**: requires a selected row, confirmation dialog, removes the row,
  re-indexes IDs sequentially.

## Technologies

Java, Swing, DefaultTableModel, JOptionPane, ActionListener lambdas,
IntelliJ IDEA Swing Designer.

## Running

1. Open the project in IntelliJ IDEA
2. Run `Main.java`
3. Login with admin / admin
