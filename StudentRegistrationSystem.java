import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

/**
 * Student Registration System
 * ---------------------------------------------------------------
 * A simple Java Swing GUI mini project that demonstrates:
 *   1. Event Sources   : buttons, text fields, combo box, check boxes, table, window
 *   2. Event Listeners : ActionListener, ItemListener, KeyListener, MouseListener, WindowListener
 *   3. Event Handling  : code inside the listener methods that reacts to the user
 *   4. Event Manager   : the inner class "EventManager" which registers and handles ALL events
 *                        in one central place.
 *
 * Compile : javac StudentRegistrationSystem.java
 * Run     : java StudentRegistrationSystem
 */
public class StudentRegistrationSystem extends JFrame {

    // ------------------------- GUI Components -------------------------
    private JTextField txtRoll, txtName, txtEmail, txtPhone;
    private JRadioButton rbMale, rbFemale, rbOther;
    private ButtonGroup genderGroup;
    private JComboBox<String> cmbCourse;
    private JCheckBox chkCricket, chkMusic, chkReading, chkCoding;
    private JTextArea txtAddress;
    private JButton btnRegister, btnUpdate, btnDelete, btnClear, btnExit;
    private JTable table;
    private DefaultTableModel model;
    private JLabel lblStatus, lblCount;

    private static final String[] COURSES = {
            "-- Select Course --", "B.Tech Computer Engineering", "B.Tech IT",
            "B.Tech Mechanical", "B.Tech Civil", "B.Tech Electronics & TC"
    };

    // The Event Manager object (handles every event of this application)
    private EventManager eventManager;

    // ------------------------- Constructor -------------------------
    public StudentRegistrationSystem() {
        setTitle("Student Registration System");
        setSize(1050, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // closing is handled by the WindowListener
        setLayout(new BorderLayout(10, 10));

        initComponents();

        // Create the Event Manager and register all listeners
        eventManager = new EventManager();
        eventManager.registerListeners();
    }

    // ------------------------- Build the UI -------------------------
    private void initComponents() {
        // ---- Title ----
        JLabel title = new JLabel("STUDENT REGISTRATION SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setOpaque(true);
        title.setBackground(new Color(33, 61, 107));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        add(title, BorderLayout.NORTH);

        // ---- Form panel (left) ----
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(33, 61, 107), 2),
                "Student Details", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14)));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        txtRoll = new JTextField(18);
        txtName = new JTextField(18);
        txtEmail = new JTextField(18);
        txtPhone = new JTextField(18);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbOther = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        genderGroup.add(rbOther);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        genderPanel.add(rbOther);

        cmbCourse = new JComboBox<>(COURSES);

        chkCricket = new JCheckBox("Cricket");
        chkMusic = new JCheckBox("Music");
        chkReading = new JCheckBox("Reading");
        chkCoding = new JCheckBox("Coding");
        JPanel hobbyPanel = new JPanel(new GridLayout(2, 2));
        hobbyPanel.add(chkCricket);
        hobbyPanel.add(chkMusic);
        hobbyPanel.add(chkReading);
        hobbyPanel.add(chkCoding);

        txtAddress = new JTextArea(3, 18);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(txtAddress);

        addRow(form, g, 0, "Roll No :", txtRoll);
        addRow(form, g, 1, "Full Name :", txtName);
        addRow(form, g, 2, "Email :", txtEmail);
        addRow(form, g, 3, "Phone :", txtPhone);
        addRow(form, g, 4, "Gender :", genderPanel);
        addRow(form, g, 5, "Course :", cmbCourse);
        addRow(form, g, 6, "Hobbies :", hobbyPanel);
        addRow(form, g, 7, "Address :", addressScroll);

        add(form, BorderLayout.WEST);

        // ---- Table (center) ----
        String[] cols = {"Roll No", "Name", "Email", "Phone", "Gender", "Course", "Hobbies", "Address"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // table is read-only
            }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(33, 61, 107), 2),
                "Registered Students", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14)));
        add(tableScroll, BorderLayout.CENTER);

        // ---- Bottom: buttons + status bar ----
        btnRegister = makeButton("Register", new Color(40, 167, 69));
        btnUpdate = makeButton("Update", new Color(0, 123, 255));
        btnDelete = makeButton("Delete", new Color(220, 53, 69));
        btnClear = makeButton("Clear", new Color(255, 140, 0));
        btnExit = makeButton("Exit", new Color(108, 117, 125));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttons.add(btnRegister);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnClear);
        buttons.add(btnExit);

        lblStatus = new JLabel("  Welcome! Fill in the details and click Register.");
        lblCount = new JLabel("Total Students: 0  ");
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
        statusBar.add(lblStatus, BorderLayout.WEST);
        statusBar.add(lblCount, BorderLayout.EAST);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(statusBar, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    private void addRow(JPanel p, GridBagConstraints g, int row, String label, JComponent field) {
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        p.add(l, g);
        g.gridx = 1;
        g.weightx = 1;
        p.add(field, g);
    }

    private JButton makeButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setPreferredSize(new Dimension(110, 34));
        return b;
    }

    // =====================================================================
    //                         EVENT MANAGER
    //  One central class that registers listeners and handles the events.
    //  - ActionListener : button clicks
    //  - ItemListener   : combo box + check box changes
    //  - KeyListener    : phone field accepts only digits (max 10)
    //  - MouseListener  : click on table row -> fill the form
    //  - WindowListener : confirm before closing the window
    // =====================================================================
    private class EventManager implements ActionListener, ItemListener {

        // ---- Step 1: Register (attach) listeners to the event sources ----
        void registerListeners() {
            // Action events (buttons)
            btnRegister.addActionListener(this);
            btnUpdate.addActionListener(this);
            btnDelete.addActionListener(this);
            btnClear.addActionListener(this);
            btnExit.addActionListener(this);

            // Item events (combo box and check boxes)
            cmbCourse.addItemListener(this);
            chkCricket.addItemListener(this);
            chkMusic.addItemListener(this);
            chkReading.addItemListener(this);
            chkCoding.addItemListener(this);

            // Key event: allow only digits and max 10 characters in the phone field
            txtPhone.addKeyListener(new KeyAdapter() {
                @Override
                public void keyTyped(KeyEvent e) {
                    char c = e.getKeyChar();
                    if (Character.isISOControl(c)) return; // let Backspace/Delete work
                    if (!Character.isDigit(c) || txtPhone.getText().length() >= 10) {
                        e.consume(); // ignore this key
                        lblStatus.setText("  Phone number accepts only 10 digits.");
                    }
                }
            });

            // Mouse event: clicking a table row loads that student into the form
            table.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    loadSelectedRow();
                }
            });

            // Window event: ask for confirmation on closing
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    confirmExit();
                }
            });
        }

        // ---- Step 2: Handle ActionEvents ----
        @Override
        public void actionPerformed(ActionEvent e) {
            Object source = e.getSource();

            if (source == btnRegister) {
                registerStudent();
            } else if (source == btnUpdate) {
                updateStudent();
            } else if (source == btnDelete) {
                deleteStudent();
            } else if (source == btnClear) {
                clearForm();
                lblStatus.setText("  Form cleared.");
            } else if (source == btnExit) {
                confirmExit();
            }
        }

        // ---- Step 3: Handle ItemEvents ----
        @Override
        public void itemStateChanged(ItemEvent e) {
            Object source = e.getSource();

            if (source == cmbCourse && e.getStateChange() == ItemEvent.SELECTED) {
                lblStatus.setText("  Course selected: " + cmbCourse.getSelectedItem());
            } else if (source instanceof JCheckBox) {
                JCheckBox cb = (JCheckBox) source;
                String state = (e.getStateChange() == ItemEvent.SELECTED) ? "added" : "removed";
                lblStatus.setText("  Hobby " + state + ": " + cb.getText());
            }
        }
    }

    // ------------------------- Event Handling Logic -------------------------

    private void registerStudent() {
        if (!validateForm()) return;

        String roll = txtRoll.getText().trim();
        if (findRow(roll) != -1) {
            showError("Roll No " + roll + " is already registered!");
            return;
        }

        model.addRow(new Object[]{
                roll, txtName.getText().trim(), txtEmail.getText().trim(),
                txtPhone.getText().trim(), getGender(), cmbCourse.getSelectedItem(),
                getHobbies(), txtAddress.getText().trim()
        });

        JOptionPane.showMessageDialog(this, "Student registered successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
        lblStatus.setText("  Registered: " + txtName.getText().trim());
        updateCount();
        clearForm();
    }

    private void updateStudent() {
        if (!validateForm()) return;

        int row = findRow(txtRoll.getText().trim());
        if (row == -1) {
            showError("No student found with this Roll No. Select a row from the table first.");
            return;
        }

        model.setValueAt(txtName.getText().trim(), row, 1);
        model.setValueAt(txtEmail.getText().trim(), row, 2);
        model.setValueAt(txtPhone.getText().trim(), row, 3);
        model.setValueAt(getGender(), row, 4);
        model.setValueAt(cmbCourse.getSelectedItem(), row, 5);
        model.setValueAt(getHobbies(), row, 6);
        model.setValueAt(txtAddress.getText().trim(), row, 7);

        lblStatus.setText("  Updated record of Roll No " + txtRoll.getText().trim());
        clearForm();
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Please select a student from the table to delete.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Delete the selected student?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            updateCount();
            clearForm();
            lblStatus.setText("  Student deleted.");
        }
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        txtRoll.setText(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtEmail.setText(model.getValueAt(row, 2).toString());
        txtPhone.setText(model.getValueAt(row, 3).toString());

        String gender = model.getValueAt(row, 4).toString();
        rbMale.setSelected(gender.equals("Male"));
        rbFemale.setSelected(gender.equals("Female"));
        rbOther.setSelected(gender.equals("Other"));

        cmbCourse.setSelectedItem(model.getValueAt(row, 5));

        String hobbies = model.getValueAt(row, 6).toString();
        chkCricket.setSelected(hobbies.contains("Cricket"));
        chkMusic.setSelected(hobbies.contains("Music"));
        chkReading.setSelected(hobbies.contains("Reading"));
        chkCoding.setSelected(hobbies.contains("Coding"));

        txtAddress.setText(model.getValueAt(row, 7).toString());
        lblStatus.setText("  Record loaded. You can Update or Delete it.");
    }

    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?", "Exit",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    // ------------------------- Helper Methods -------------------------

    private boolean validateForm() {
        String roll = txtRoll.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();

        if (roll.isEmpty()) { showError("Roll No is required."); txtRoll.requestFocus(); return false; }
        if (name.isEmpty() || !name.matches("[a-zA-Z ]+")) {
            showError("Enter a valid name (letters and spaces only).");
            txtName.requestFocus();
            return false;
        }
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            showError("Enter a valid email address.");
            txtEmail.requestFocus();
            return false;
        }
        if (!phone.matches("\\d{10}")) {
            showError("Phone number must be exactly 10 digits.");
            txtPhone.requestFocus();
            return false;
        }
        if (getGender().isEmpty()) { showError("Please select a gender."); return false; }
        if (cmbCourse.getSelectedIndex() == 0) { showError("Please select a course."); return false; }
        if (txtAddress.getText().trim().isEmpty()) {
            showError("Address is required.");
            txtAddress.requestFocus();
            return false;
        }
        return true;
    }

    private String getGender() {
        if (rbMale.isSelected()) return "Male";
        if (rbFemale.isSelected()) return "Female";
        if (rbOther.isSelected()) return "Other";
        return "";
    }

    private String getHobbies() {
        StringBuilder sb = new StringBuilder();
        if (chkCricket.isSelected()) sb.append("Cricket, ");
        if (chkMusic.isSelected()) sb.append("Music, ");
        if (chkReading.isSelected()) sb.append("Reading, ");
        if (chkCoding.isSelected()) sb.append("Coding, ");
        if (sb.length() == 0) return "None";
        return sb.substring(0, sb.length() - 2); // remove last ", "
    }

    private int findRow(String roll) {
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(roll)) return i;
        }
        return -1;
    }

    private void clearForm() {
        txtRoll.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        genderGroup.clearSelection();
        cmbCourse.setSelectedIndex(0);
        chkCricket.setSelected(false);
        chkMusic.setSelected(false);
        chkReading.setSelected(false);
        chkCoding.setSelected(false);
        txtAddress.setText("");
        table.clearSelection();
        txtRoll.requestFocus();
    }

    private void updateCount() {
        lblCount.setText("Total Students: " + model.getRowCount() + "  ");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Validation Error", JOptionPane.ERROR_MESSAGE);
        lblStatus.setText("  " + msg);
    }

    // ------------------------- main -------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationSystem().setVisible(true));
    }
}