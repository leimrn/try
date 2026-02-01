import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration {
    public static void main(String[] args) {

        // --- Main Window ---
        JFrame frame = new JFrame("Registration Form");
        frame.setSize(1500, 1500); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Absolute positioning

        // --- NAME SECTION ---
        JLabel nameLabel = new JLabel("Name: ");
        nameLabel.setLocation(50, 30);
        nameLabel.setSize(80, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setLocation(130, 30);
        nameField.setSize(200, 25);
        frame.add(nameField);

        // --- MOBILE SECTION ---
        JLabel mobileLabel = new JLabel("Mobile: ");
        mobileLabel.setLocation(50, 70);
        mobileLabel.setSize(80, 25);
        frame.add(mobileLabel);

        JTextField mobileField = new JTextField();
        mobileField.setLocation(130, 70);
        mobileField.setSize(200, 25);
        frame.add(mobileField);

        // --- GENDER SECTION ---
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setLocation(50, 110);
        genderLabel.setSize(80, 25);
        frame.add(genderLabel);

        JRadioButton r1 = new JRadioButton("Male");
        r1.setLocation(130, 110);
        r1.setSize(60, 25);
        
        JRadioButton r2 = new JRadioButton("Female");
        r2.setLocation(200, 110);
        r2.setSize(80, 25);

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        
        frame.add(r1);
        frame.add(r2);

        // --- DOB SECTION ---
        JLabel dobLabel = new JLabel("DOB:");
        dobLabel.setLocation(50, 150);
        dobLabel.setSize(80, 25);
        frame.add(dobLabel);

        // Days
        String[] day = new String[31];
        for (int i = 0; i < 31; i++) {
            day[i] = String.valueOf(i + 1);
        }
        JComboBox<String> dayBox = new JComboBox<>(day);
        dayBox.setLocation(130, 150);
        dayBox.setSize(50, 25);
        frame.add(dayBox);

        // Months
        String[] months = {"January", "February", "March", "April", "May", "June", 
                           "July", "August", "September", "October", "November", "December"};
        JComboBox<String> monthsBox = new JComboBox<>(months);
        monthsBox.setLocation(190, 150);
        monthsBox.setSize(100, 25);
        frame.add(monthsBox);

        // Years
        String[] years = new String[77];
        for (int i = 0; i < 77; i++) {
            years[i] = String.valueOf(2026 - i);
        }
        JComboBox<String> yearsBox = new JComboBox<>(years);
        yearsBox.setLocation(300, 150);
        yearsBox.setSize(80, 25);
        frame.add(yearsBox);
        
        // --- ADDRESS SECTION ---
        JLabel addressLabel = new JLabel("Address: ");
        addressLabel.setLocation(50, 190);
        addressLabel.setSize(80, 25);
        frame.add(addressLabel);

        JTextArea addressField = new JTextArea();
        addressField.setLocation(130, 190);
        addressField.setSize(200, 50);
        addressField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        frame.add(addressField);

        // --- TERMS AND CONDITIONS ---
        JCheckBox cb = new JCheckBox("Accept terms and Conditions");
        cb.setLocation(130, 260);
        cb.setSize(250, 25);
        cb.setSelected(true);
        frame.add(cb);

// ==================== RIGHT SIDE (RESULTS) ====================

        JLabel resultLabel = new JLabel("Result Output:");
        resultLabel.setLocation(450, 30);
        resultLabel.setSize(100, 25);
        frame.add(resultLabel);

        JTextArea resultArea = new JTextArea();
        resultArea.setLocation(450, 60);
        resultArea.setSize(350, 300);
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        resultArea.setEditable(false); // Make it read-only
        frame.add(resultArea);

        // ==================== BUTTONS ====================

        // --- SUBMIT BUTTON ---
        JButton subbutton = new JButton("Submit");
        subbutton.setLocation(130, 300);
        subbutton.setSize(100, 30);
        frame.add(subbutton);

        // Action: Gather all data and show in resultArea
        subbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (cb.isSelected()) {
                    String name = nameField.getText();
                    String mobile = mobileField.getText();
                    String gender = r1.isSelected() ? "Male" : "Female";
                    String dob = dayBox.getSelectedItem() + " " + monthsBox.getSelectedItem() + " " + yearsBox.getSelectedItem();
                    String address = addressField.getText();

                    resultArea.setText(" Registration Successful! \n" +
                                       "-------------------------\n" +
                                       " Name    : " + name + "\n" +
                                       " Mobile  : " + mobile + "\n" +
                                       " Gender  : " + gender + "\n" +
                                       " DOB     : " + dob + "\n" +
                                       " Address : " + address + "\n");
                } else {
                    resultArea.setText("Please accept the Terms and Conditions.");
                }
            }
        });

        // --- RESET BUTTON ---
        JButton resetButton = new JButton("Reset");
        resetButton.setLocation(240, 300);
        resetButton.setSize(100, 30);
        frame.add(resetButton);

        // Action: Clear all fields
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                mobileField.setText("");
                addressField.setText("");
                resultArea.setText("");
                dayBox.setSelectedIndex(0);
                monthsBox.setSelectedIndex(0);
                yearsBox.setSelectedIndex(0);
                r1.setSelected(true);
                cb.setSelected(true);
            }
        });

        frame.setVisible(true);
    }
}
