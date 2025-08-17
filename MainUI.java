import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import javax.swing.table.DefaultTableCellRenderer;
public class MainUI {
    private static JFrame frame;
    private static JTable dataTable;
    private static DefaultTableModel tableModel;
    private static JComboBox<String> collectionTypeComboBox;
    private static Collection<String> currentCollection = new ArrayList<>();
    private static JTextField nameField, marksField, gradeField, empNameField, salaryField, empGradeField;
    private static JCheckBox isPassedCheckBox, isActiveCheckBox;

    public static void main(String[] args) {
        // Use system look and feel for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        frame = new JFrame("Database Viewer - Enhanced GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setMinimumSize(new Dimension(800, 500));
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(45, 45, 45));


        // Color scheme
        Color primaryColor = new Color(0, 120, 215); // Blue
        Color secondaryColor = new Color(245, 245, 245); // Light gray
        Color accentColor = new Color(255, 64, 129); // Pink
        

        // Table setup
        tableModel = new DefaultTableModel();
        dataTable = new JTable(tableModel);
        dataTable.setRowHeight(25);
        dataTable.setGridColor(Color.LIGHT_GRAY);
        dataTable.setSelectionBackground(new Color(128, 0, 0));
        dataTable.setSelectionForeground(Color.WHITE);
        JScrollPane tableScrollPane = new JScrollPane(dataTable);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(tableScrollPane, BorderLayout.CENTER);

        // Top panel for collection type
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(secondaryColor);
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        String[] collectionTypes = {"TreeSet", "HashSet", "LinkedList", "ArrayList"};
        collectionTypeComboBox = new JComboBox<>(collectionTypes);
        collectionTypeComboBox.setBackground(Color.WHITE);
        topPanel.add(new JLabel("Collection Type:"));
        topPanel.add(collectionTypeComboBox);
        /*frame.add(topPanel, BorderLayout.NORTH);*/

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        buttonPanel.setBackground(secondaryColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Color maroon = new Color(128, 0, 0);


        // Style buttons
        JButton[] buttons = {
            createStyledButton("Insert Student", primaryColor),
            createStyledButton("Insert Employee", primaryColor),
            createStyledButton("Update Student", primaryColor),
            createStyledButton("Update Employee", primaryColor),
            createStyledButton("Delete Student", primaryColor),
            createStyledButton("Delete Employee", primaryColor),
            createStyledButton("View Students", primaryColor),
            createStyledButton("View Employees", primaryColor),
            createStyledButton("Clear Table", new Color(100, 100, 100)),
            createStyledButton("Exit", maroon)
        };

        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Default collection setup
        setCollection((String) collectionTypeComboBox.getSelectedItem());

        // Event listeners
        collectionTypeComboBox.addActionListener(e -> {
            String selected = (String) collectionTypeComboBox.getSelectedItem();
            setCollection(selected);
            JOptionPane.showMessageDialog(frame, "Collection changed to: " + selected, "Info", JOptionPane.INFORMATION_MESSAGE);
        });

        buttons[0].addActionListener(e -> showInsertStudentForm());
        buttons[1].addActionListener(e -> showInsertEmployeeForm());
        buttons[2].addActionListener(e -> updateStudent());
        buttons[3].addActionListener(e -> updateEmployee());
        buttons[4].addActionListener(e -> deleteStudent());
        buttons[5].addActionListener(e -> deleteEmployee());
        buttons[6].addActionListener(e -> viewStudents());
        buttons[7].addActionListener(e -> viewEmployees());
        buttons[8].addActionListener(e -> clearTable());
        buttons[9].addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    private static JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(new Color(173, 216, 230));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Times New Roman", Font.BOLD, 18));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }

    private static void setCollection(String type) {
        switch (type) {
            case "TreeSet":
                currentCollection = new TreeSet<>(Comparator.naturalOrder());
                break;
            case "HashSet":
                currentCollection = new HashSet<>();
                break;
            case "LinkedList":
                currentCollection = new LinkedList<>();
                break;
            default:
                currentCollection = new ArrayList<>();
        }
    }

    private static void showInsertStudentForm() {
        // Create a nice font
        Font labelFont = new Font("Times New Roman", Font.BOLD, 16);
        Font fieldFont = new Font("Times New Roman", Font.PLAIN, 14);

        // Colors
        Color bgColor = new Color(245, 245, 245); // Light gray background
        Color fieldBgColor = new Color(255, 255, 255); // White fields
        Color accentColor = new Color(135, 206, 235); // Sky blue

        // Create panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Components
        nameField = new JTextField(15);
        marksField = new JTextField(15);
        gradeField = new JTextField(15);
        isPassedCheckBox = new JCheckBox("Passed");
        isPassedCheckBox.setFont(labelFont);
        isPassedCheckBox.setBackground(bgColor);

        // Apply field styling
        JTextField[] fields = { nameField, marksField, gradeField };
        for (JTextField field : fields) {
            field.setFont(fieldFont);
            field.setBackground(fieldBgColor);
        }

        // Row 1 - Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        // Row 2 - Marks
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Marks:"), gbc);
        gbc.gridx = 1;
        panel.add(marksField, gbc);

        // Row 3 - Grade
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Grade:"), gbc);
        gbc.gridx = 1;
        panel.add(gradeField, gbc);

        // Row 4 - Passed Checkbox
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(isPassedCheckBox, gbc);

        // Set label fonts
        for (Component comp : panel.getComponents()) {
            if (comp instanceof JLabel) {
                comp.setFont(labelFont);
            }
        }

        int option = JOptionPane.showConfirmDialog(
            frame,
            panel,
            "Insert Student",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            insertStudent();
        }
    }

    private static void showInsertEmployeeForm() {
        // Fonts and colors
        Font labelFont = new Font("Times New Roman", Font.BOLD, 16);
        Font fieldFont = new Font("Times New Roman", Font.PLAIN, 14);
        Color bgColor = new Color(245, 245, 245); // Light gray
        Color fieldBgColor = Color.WHITE;
        Color accentColor = new Color(135, 206, 235); // Sky blue

        // Panel setup
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fields
        empNameField = new JTextField(15);
        salaryField = new JTextField(15);
        empGradeField = new JTextField(15);
        isActiveCheckBox = new JCheckBox("Active");
        isActiveCheckBox.setFont(labelFont);
        isActiveCheckBox.setBackground(bgColor);

        // Style input fields
        JTextField[] fields = { empNameField, salaryField, empGradeField };
        for (JTextField field : fields) {
            field.setFont(fieldFont);
            field.setBackground(fieldBgColor);
        }

        // Row 1 - Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(empNameField, gbc);

        // Row 2 - Salary
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Salary:"), gbc);
        gbc.gridx = 1;
        panel.add(salaryField, gbc);

        // Row 3 - Grade
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Grade:"), gbc);
        gbc.gridx = 1;
        panel.add(empGradeField, gbc);

        // Row 4 - Active Checkbox
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(isActiveCheckBox, gbc);

        // Set label fonts
        for (Component comp : panel.getComponents()) {
            if (comp instanceof JLabel) {
                comp.setFont(labelFont);
            }
        }

        // Show dialog
        int option = JOptionPane.showConfirmDialog(
            frame,
            panel,
            "Insert Employee",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (option == JOptionPane.OK_OPTION) {
            insertEmployee();
        }
    }


    private static void insertStudent() {
        try {
            String name = nameField.getText().trim();
            float marks = Float.parseFloat(marksField.getText().trim());
            char grade = gradeField.getText().trim().charAt(0);
            boolean isPassed = isPassedCheckBox.isSelected();

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO students (name, marks, grade, is_passed) VALUES (?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, name);
                    stmt.setFloat(2, marks);
                    stmt.setString(3, String.valueOf(grade));
                    stmt.setBoolean(4, isPassed);
                    stmt.executeUpdate();
                    JOptionPane.showMessageDialog(frame, "Student inserted: " + name, "Success", JOptionPane.INFORMATION_MESSAGE);
                    currentCollection.add(name);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void insertEmployee() {
        try {
            String name = empNameField.getText().trim();
            float salary = Float.parseFloat(salaryField.getText().trim());
            char grade = empGradeField.getText().trim().charAt(0);
            boolean isActive = isActiveCheckBox.isSelected();

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO employees (name, salary, grade, is_active) VALUES (?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, name);
                    stmt.setFloat(2, salary);
                    stmt.setString(3, String.valueOf(grade));
                    stmt.setBoolean(4, isActive);
                    stmt.executeUpdate();
                    JOptionPane.showMessageDialog(frame, "Employee inserted: " + name, "Success", JOptionPane.INFORMATION_MESSAGE);
                    currentCollection.add(name);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void updateStudent() {
        try {
            // Panel Setup
            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(new Color(240, 248, 255)); // AliceBlue
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            Font labelFont = new Font("Times New Roman", Font.BOLD, 16);
            Font fieldFont = new Font("Times New Roman", Font.PLAIN, 14);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // ID field
            JLabel idLabel = new JLabel("Student ID:");
            idLabel.setFont(labelFont);
            JTextField idField = new JTextField(15);
            idField.setFont(fieldFont);

            gbc.gridx = 0; gbc.gridy = 0;
            panel.add(idLabel, gbc);
            gbc.gridx = 1;
            panel.add(idField, gbc);

            // Attribute ComboBox
            JLabel attrLabel = new JLabel("Select Attribute:");
            attrLabel.setFont(labelFont);
            String[] options = {"Name", "Marks", "Grade", "Is Passed"};
            JComboBox<String> attrBox = new JComboBox<>(options);
            attrBox.setFont(fieldFont);
            attrBox.setBackground(Color.WHITE);

            gbc.gridx = 0; gbc.gridy = 1;
            panel.add(attrLabel, gbc);
            gbc.gridx = 1;
            panel.add(attrBox, gbc);

            // Value field (changes dynamically)
            JLabel valueLabel = new JLabel("New Value:");
            valueLabel.setFont(labelFont);
            JTextField valueField = new JTextField(15);
            valueField.setFont(fieldFont);

            JCheckBox isPassedCheckbox = new JCheckBox("Passed?");
            isPassedCheckbox.setFont(labelFont);
            isPassedCheckbox.setBackground(new Color(240, 248, 255));
            isPassedCheckbox.setVisible(false);

            gbc.gridx = 0; gbc.gridy = 2;
            panel.add(valueLabel, gbc);
            gbc.gridx = 1;
            panel.add(valueField, gbc);

            gbc.gridx = 1; gbc.gridy = 2;
            panel.add(isPassedCheckbox, gbc);

            // Listen to attribute selection
            attrBox.addActionListener(e -> {
                String selected = (String) attrBox.getSelectedItem();
                if ("Is Passed".equals(selected)) {
                    valueField.setVisible(false);
                    isPassedCheckbox.setVisible(true);
                } else {
                    valueField.setVisible(true);
                    isPassedCheckbox.setVisible(false);
                }
                panel.revalidate();
                panel.repaint();
            });

            // Show dialog
            int result = JOptionPane.showConfirmDialog(frame, panel, "Update Student",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                int id = Integer.parseInt(idField.getText().trim());
                String attribute = (String) attrBox.getSelectedItem();
                Object value;

                if (id <= 0) {
                    JOptionPane.showMessageDialog(frame, "Invalid Student ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                switch (attribute) {
                    case "Name":
                        String name = valueField.getText().trim();
                        if (name.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        value = name;
                        break;
                    case "Marks":
                        value = Float.parseFloat(valueField.getText().trim());
                        break;
                    case "Grade":
                        String grade = valueField.getText().trim();
                        if (grade.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Grade cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        value = grade;  // store full string now, not just first char
                        break;

                    case "Is Passed":
                        value = isPassedCheckbox.isSelected();
                        break;
                    default:
                        JOptionPane.showMessageDialog(frame, "Unknown attribute.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                }

                String sql = "UPDATE students SET " + getSqlColumn(attribute) + " = ? WHERE id = ?";

                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setObject(1, value);
                    stmt.setInt(2, id);
                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(frame, "Student ID " + id + " updated (" + attribute + ").",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "No student found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private static void updateEmployee() {
        try {
            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(new Color(255, 250, 240)); // FloralWhite
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            Font labelFont = new Font("Times New Roman", Font.BOLD, 16);
            Font fieldFont = new Font("Times New Roman", Font.PLAIN, 14);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // ID field
            JLabel idLabel = new JLabel("Employee ID:");
            idLabel.setFont(labelFont);
            JTextField idField = new JTextField(15);
            idField.setFont(fieldFont);

            gbc.gridx = 0; gbc.gridy = 0;
            panel.add(idLabel, gbc);
            gbc.gridx = 1;
            panel.add(idField, gbc);

            // Attribute dropdown
            JLabel attrLabel = new JLabel("Select Attribute:");
            attrLabel.setFont(labelFont);
            String[] options = {"name", "salary", "grade", "is_active"};
            JComboBox<String> attrBox = new JComboBox<>(options);
            attrBox.setFont(fieldFont);
            attrBox.setBackground(Color.WHITE);

            gbc.gridx = 0; gbc.gridy = 1;
            panel.add(attrLabel, gbc);
            gbc.gridx = 1;
            panel.add(attrBox, gbc);

            // Value input
            JLabel valueLabel = new JLabel("New Value:");
            valueLabel.setFont(labelFont);
            JTextField valueField = new JTextField(15);
            valueField.setFont(fieldFont);

            JCheckBox isActiveCheckbox = new JCheckBox("Active?");
            isActiveCheckbox.setFont(labelFont);
            isActiveCheckbox.setBackground(new Color(255, 250, 240));
            isActiveCheckbox.setVisible(false);

            gbc.gridx = 0; gbc.gridy = 2;
            panel.add(valueLabel, gbc);
            gbc.gridx = 1;
            panel.add(valueField, gbc);

            gbc.gridx = 1; gbc.gridy = 2;
            panel.add(isActiveCheckbox, gbc);

            // Change visibility based on selected attribute
            attrBox.addActionListener(e -> {
                String selected = (String) attrBox.getSelectedItem();
                if ("is_active".equals(selected)) {
                    valueField.setVisible(false);
                    isActiveCheckbox.setVisible(true);
                } else {
                    valueField.setVisible(true);
                    isActiveCheckbox.setVisible(false);
                }
                panel.revalidate();
                panel.repaint();
            });

            int result = JOptionPane.showConfirmDialog(frame, panel, "Update Employee",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                int id = Integer.parseInt(idField.getText().trim());
                String attribute = (String) attrBox.getSelectedItem();
                Object value;

                if (id <= 0) {
                    JOptionPane.showMessageDialog(frame, "Invalid Employee ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                switch (attribute) {
                    case "name":
                        String name = valueField.getText().trim();
                        if (name.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        value = name;
                        break;
                    case "salary":
                        value = Float.parseFloat(valueField.getText().trim());
                        break;
                    case "grade":
                        String grade = valueField.getText().trim();
                        if (grade.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Grade cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        value = grade;
                        break;

                    case "is_active":
                        value = isActiveCheckbox.isSelected();
                        break;
                    default:
                        JOptionPane.showMessageDialog(frame, "Unknown attribute.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                }

                String sql = "UPDATE employees SET " + attribute + " = ? WHERE id = ?";

                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setObject(1, value);
                    stmt.setInt(2, id);
                    int rowsAffected = stmt.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(frame, "Employee ID " + id + " updated: " + attribute + ".",
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "No employee found with ID " + id + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private static void deleteStudent() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter Student ID to Delete:"));
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "DELETE FROM students WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, id);
                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(frame, "Student deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "No student found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void deleteEmployee() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter Employee ID to Delete:"));
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "DELETE FROM employees WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, id);
                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(frame, "Employee deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "No employee found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void viewStudents() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM students";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

                // Create a custom dialog box for collection choice
                JDialog collectionDialog = new JDialog(frame, "Select Collection", true);
                collectionDialog.setLayout(new GridBagLayout());
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.insets = new Insets(10, 10, 10, 10);

                JLabel promptLabel = new JLabel("Choose a Collection Type:");
                promptLabel.setFont(new Font("Arial", Font.BOLD, 14));
                gbc.gridx = 0;
                gbc.gridy = 0;
                gbc.gridwidth = 2;
                collectionDialog.add(promptLabel, gbc);

                String[] collectionOptions = {"ArrayList", "LinkedList", "HashSet", "TreeSet"};
                JComboBox<String> collectionComboBox = new JComboBox<>(collectionOptions);
                collectionComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
                gbc.gridy = 1;
                collectionDialog.add(collectionComboBox, gbc);

                // OK and Cancel buttons
                JButton okButton = new JButton("OK");
                JButton cancelButton = new JButton("Cancel");
                okButton.setFont(new Font("Arial", Font.PLAIN, 13));
                cancelButton.setFont(new Font("Arial", Font.PLAIN, 13));

                gbc.gridy = 2;
                gbc.gridwidth = 1;
                gbc.gridx = 0;
                collectionDialog.add(okButton, gbc);

                gbc.gridx = 1;
                collectionDialog.add(cancelButton, gbc);

                // OK button logic
                okButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String choice = (String) collectionComboBox.getSelectedItem();

                        Collection<Student> studentCollection;
                        switch (choice) {
                            case "LinkedList":
                                studentCollection = new LinkedList<>();
                                break;
                            case "HashSet":
                                studentCollection = new HashSet<>();
                                break;
                            case "TreeSet":
                                studentCollection = new TreeSet<>();
                                break;
                            default:
                                studentCollection = new ArrayList<>();
                        }

                        try {
                            while (rs.next()) {
                                Student student = new Student(
                                        rs.getInt("id"),
                                        rs.getString("name"),
                                        rs.getFloat("marks"),
                                        rs.getString("grade"),
                                        rs.getBoolean("is_passed")
                                );
                                studentCollection.add(student);
                            }

                            tableModel.setRowCount(0);
                            tableModel.setColumnIdentifiers(new String[]{"Student ID", "Student Name", "Marks Obtained", "Grade", "Pass Status"});

                            if (studentCollection.isEmpty()) {
                                JOptionPane.showMessageDialog(frame, "No students found.", "Info", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                for (Student student : studentCollection) {
                                    tableModel.addRow(new Object[]{
                                            student.getId(),
                                            student.getName(),
                                            student.getMarks(),
                                            student.getGrade(),
                                            student.isPassed()
                                    });
                                }
                                JOptionPane.showMessageDialog(frame, "Students displayed using " + choice, "Success", JOptionPane.INFORMATION_MESSAGE);
                            }

                            // Set font size of the table content
                            Font newFont = new Font("Arial", Font.PLAIN, 14);
                            dataTable.setFont(newFont);
                            dataTable.setRowHeight(30);

                            // Adjust column widths
                            dataTable.getColumnModel().getColumn(0).setPreferredWidth(80);
                            dataTable.getColumnModel().getColumn(1).setPreferredWidth(200);
                            dataTable.getColumnModel().getColumn(2).setPreferredWidth(120);
                            dataTable.getColumnModel().getColumn(3).setPreferredWidth(100);
                            dataTable.getColumnModel().getColumn(4).setPreferredWidth(120);

                            // Custom rendering for table rows
                            dataTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                                @Override
                                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                                    Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                                    if (column == 4) {
                                        boolean isPassed = (boolean) table.getValueAt(row, column);
                                        if (isPassed) {
                                            cellComponent.setBackground(new Color(144, 238, 144));
                                        } else {
                                            cellComponent.setBackground(new Color(255, 99, 71));
                                        }
                                    } else {
                                        if (row % 2 == 0) {
                                            cellComponent.setBackground(new Color(230, 230, 250));
                                        } else {
                                            cellComponent.setBackground(new Color(255, 228, 225));
                                        }
                                    }

                                    if (isSelected) {
                                        cellComponent.setBackground(new Color(135, 206, 250));
                                    }

                                    return cellComponent;
                                }
                            });
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(frame, "Error fetching student data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        }
                        collectionDialog.dispose();  // Close the dialog after selection
                    }
                });

                // Cancel button logic
                cancelButton.addActionListener(e -> collectionDialog.dispose());

                // Final dialog settings
                collectionDialog.setSize(350, 200);
                collectionDialog.setResizable(false);
                collectionDialog.setLocationRelativeTo(frame);
                collectionDialog.setVisible(true);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private static void viewEmployees() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM employees";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

                // Create a custom dialog box for collection choice
                JDialog collectionDialog = new JDialog(frame, "Select Collection", true);
                collectionDialog.setLayout(new BorderLayout());

                JLabel titleLabel = new JLabel("Choose collection type to store and display employees:");
                titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
                titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                collectionDialog.add(titleLabel, BorderLayout.NORTH);

                String[] collectionOptions = {"ArrayList", "LinkedList", "HashSet", "TreeSet"};
                JComboBox<String> collectionComboBox = new JComboBox<>(collectionOptions);
                collectionComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
                collectionComboBox.setPreferredSize(new Dimension(300, 30));

                JPanel centerPanel = new JPanel();
                centerPanel.add(collectionComboBox);
                collectionDialog.add(centerPanel, BorderLayout.CENTER);

                // Buttons panel
                JPanel buttonPanel = new JPanel();
                JButton okButton = new JButton("OK");
                JButton cancelButton = new JButton("Cancel");
                okButton.setFont(new Font("Arial", Font.PLAIN, 14));
                cancelButton.setFont(new Font("Arial", Font.PLAIN, 14));
                buttonPanel.add(okButton);
                buttonPanel.add(cancelButton);
                collectionDialog.add(buttonPanel, BorderLayout.SOUTH);

                okButton.addActionListener(e -> {
                    String choice = (String) collectionComboBox.getSelectedItem();

                    Collection<Employee> employees;
                    switch (choice) {
                        case "LinkedList":
                            employees = new LinkedList<>();
                            break;
                        case "HashSet":
                            employees = new HashSet<>();
                            break;
                        case "TreeSet":
                            employees = new TreeSet<>();
                            break;
                        default:
                            employees = new ArrayList<>();
                    }

                    try {
                        while (rs.next()) {
                            Employee emp = new Employee(
                                    rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getFloat("salary"),
                                    rs.getString("grade"),
                                    rs.getBoolean("is_active")
                            );
                            employees.add(emp);
                        }

                        tableModel.setRowCount(0);
                        tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Salary", "Grade", "Active"});

                        if (employees.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "No employees found.", "Info", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            for (Employee emp : employees) {
                                tableModel.addRow(new Object[]{
                                        emp.getId(),
                                        emp.getName(),
                                        emp.getSalary(),
                                        emp.getGrade(),
                                        emp.isActive()
                                });
                            }
                            JOptionPane.showMessageDialog(frame, "Employees displayed using " + choice, "Success", JOptionPane.INFORMATION_MESSAGE);
                        }

                        dataTable.setFont(new Font("Arial", Font.PLAIN, 14));
                        dataTable.setRowHeight(30);
                        dataTable.getColumnModel().getColumn(0).setPreferredWidth(50);
                        dataTable.getColumnModel().getColumn(1).setPreferredWidth(200);
                        dataTable.getColumnModel().getColumn(2).setPreferredWidth(100);
                        dataTable.getColumnModel().getColumn(3).setPreferredWidth(100);
                        dataTable.getColumnModel().getColumn(4).setPreferredWidth(80);

                        dataTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                            @Override
                            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                                Component cellComponent = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                                if (row % 2 == 0) {
                                    cellComponent.setBackground(new Color(230, 230, 250));
                                } else {
                                    cellComponent.setBackground(new Color(255, 228, 225));
                                }

                                if (column == 4) {
                                    boolean isActive = (boolean) table.getValueAt(row, column);
                                    if (isActive) {
                                        cellComponent.setBackground(new Color(144, 238, 144));
                                    } else {
                                        cellComponent.setBackground(new Color(255, 99, 71));
                                    }
                                }

                                if (isSelected) {
                                    cellComponent.setBackground(new Color(135, 206, 250));
                                }

                                return cellComponent;
                            }
                        });

                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(frame, "Error fetching employee data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    collectionDialog.dispose();
                });

                cancelButton.addActionListener(e -> collectionDialog.dispose());

                collectionDialog.setSize(450, 200);
                collectionDialog.setLocationRelativeTo(frame);
                collectionDialog.setVisible(true);

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }



    private static void clearTable() {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
        JOptionPane.showMessageDialog(frame, "Table cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private static String getSqlColumn(String attribute) {
        switch (attribute) {
            case "Name": return "name";
            case "Marks": return "marks";
            case "Grade": return "grade";
            case "Is Passed": return "is_passed";
            default: return "";
        }
    }
}