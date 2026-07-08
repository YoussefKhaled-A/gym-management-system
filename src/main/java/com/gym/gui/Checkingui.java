package com.gym.gui;

import com.gym.model.Attendance;
import com.gym.service.AttendanceService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Checkingui extends JFrame {
    private JTextField txtMemberId;
    private JTextField txtAttendanceId;
    private JButton btnCheckIn;
    private JButton btnCheckOut;
    private JButton btnViewHistory;
    private JTextArea txtOutput;
    private JButton btnClear;

    private AttendanceService attendanceService;

    public Checkingui() {
        attendanceService = new AttendanceService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Member Check-In / Check-Out");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Attendance Management", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Member Information"));

        formPanel.add(new JLabel("Member ID (for Check-In):"));
        txtMemberId = new JTextField("M001");
        formPanel.add(txtMemberId);

        formPanel.add(new JLabel("Attendance ID (for Check-Out):"));
        txtAttendanceId = new JTextField();
        formPanel.add(txtAttendanceId);

        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnCheckIn = new JButton("✓ Check In");
        btnCheckIn.setFont(new Font("Arial", Font.BOLD, 14));
        btnCheckIn.setBackground(new Color(76, 175, 80));
        btnCheckIn.setForeground(Color.GREEN);
        btnCheckIn.setFocusPainted(false);
        btnCheckIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkIn();
            }
        });
        buttonPanel.add(btnCheckIn);

        btnCheckOut = new JButton("✗ Check Out");
        btnCheckOut.setFont(new Font("Arial", Font.BOLD, 14));
        btnCheckOut.setBackground(new Color(255, 152, 0));
        btnCheckOut.setForeground(Color.WHITE);
        btnCheckOut.setFocusPainted(false);
        btnCheckOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkOut();
            }
        });
        buttonPanel.add(btnCheckOut);

        btnViewHistory = new JButton("📋 View History");
        btnViewHistory.setFont(new Font("Arial", Font.BOLD, 14));
        btnViewHistory.setBackground(new Color(33, 150, 243));
        btnViewHistory.setForeground(Color.WHITE);
        btnViewHistory.setFocusPainted(false);
        btnViewHistory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewHistory();
            }
        });
        buttonPanel.add(btnViewHistory);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        buttonPanel.add(btnClear);

        // Output area
        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output / Attendance Records"));

        txtOutput = new JTextArea(22, 60);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        outputPanel.add(scrollPane, BorderLayout.CENTER);

        // Combine panels
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(outputPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Show instructions
        showInstructions();
    }

    private void showInstructions() {
        txtOutput.append("=== ATTENDANCE SYSTEM ===\n\n");
        txtOutput.append("How to use:\n");
        txtOutput.append("1. Check In: Enter Member ID and click 'Check In'\n");
        txtOutput.append("2. Check Out: Copy Attendance ID from check-in, paste it, click 'Check Out'\n");
        txtOutput.append("3. View History: See all attendance records from MongoDB\n\n");
        txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
    }

    private void checkIn() {
        try {
            String memberId = txtMemberId.getText().trim();

            if (memberId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Attendance attendance = attendanceService.checkIn(memberId);

            txtOutput.append("✓ MEMBER CHECKED IN!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Attendance ID: " + attendance.getAttendanceId() + "\n");
            txtOutput.append("Member ID: " + attendance.getMemberId() + "\n");
            txtOutput.append("Check-In Time: " + attendance.getCheckInTime() + "\n");
            txtOutput.append("Type: " + attendance.getType() + "\n");
            txtOutput.append("✓ Saved to MongoDB!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("💡 Copy this Attendance ID for check-out:\n");
            txtOutput.append("   " + attendance.getAttendanceId() + "\n\n");

            // Auto-fill attendance ID field
            txtAttendanceId.setText(attendance.getAttendanceId());

            JOptionPane.showMessageDialog(this,
                    "Member checked in successfully!\nAttendance ID: " + attendance.getAttendanceId(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void checkOut() {
        try {
            String attendanceId = txtAttendanceId.getText().trim();

            if (attendanceId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Attendance ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Attendance attendance = attendanceService.findAttendanceById(attendanceId);
            if (attendance == null) {
                txtOutput.append("✗ ERROR: Attendance record not found: " + attendanceId + "\n\n");
                JOptionPane.showMessageDialog(this, "Attendance record not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (attendance.getCheckOutTime() != null) {
                txtOutput.append("⚠ WARNING: Member already checked out!\n");
                txtOutput.append("   Check-Out Time: " + attendance.getCheckOutTime() + "\n\n");
                JOptionPane.showMessageDialog(this, "Member already checked out!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            attendanceService.checkOut(attendanceId);

            // Refresh from DB
            attendance = attendanceService.findAttendanceById(attendanceId);

            txtOutput.append("✓ MEMBER CHECKED OUT!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Attendance ID: " + attendance.getAttendanceId() + "\n");
            txtOutput.append("Member ID: " + attendance.getMemberId() + "\n");
            txtOutput.append("Check-In: " + attendance.getCheckInTime() + "\n");
            txtOutput.append("Check-Out: " + attendance.getCheckOutTime() + "\n");
            txtOutput.append("✓ Updated in MongoDB!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            JOptionPane.showMessageDialog(this,
                    "Member checked out successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewHistory() {
        try {
            String memberId = txtMemberId.getText().trim();

            if (memberId.isEmpty()) {
                // Show all attendances
                List<Attendance> attendances = attendanceService.getAllAttendances();
                displayAttendances(attendances, "All Attendance Records");
            } else {
                // Show member-specific attendances
                List<Attendance> attendances = attendanceService.getAttendancesByMemberId(memberId);
                displayAttendances(attendances, "Attendance History for " + memberId);
            }

        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
        }
    }

    private void displayAttendances(List<Attendance> attendances, String title) {
        txtOutput.append("=== " + title + " ===\n\n");

        if (attendances.isEmpty()) {
            txtOutput.append("No attendance records found.\n\n");
        } else {
            int count = 1;
            for (Attendance attendance : attendances) {
                txtOutput.append(count++ + ". Attendance ID: " + attendance.getAttendanceId() + "\n");
                txtOutput.append("   Member: " + attendance.getMemberId() + "\n");
                txtOutput.append("   Type: " + attendance.getType() + "\n");

                if (attendance.getSessionId() != null) {
                    txtOutput.append("   Session ID: " + attendance.getSessionId() + "\n");
                }

                txtOutput.append("   Check-In: " + attendance.getCheckInTime() + "\n");

                if (attendance.getCheckOutTime() != null) {
                    txtOutput.append("   Check-Out: " + attendance.getCheckOutTime() + "\n");
                } else {
                    txtOutput.append("   Check-Out: Not yet checked out\n");
                }

                txtOutput.append("   ─────────────────────────────────────\n");
            }
            txtOutput.append("\nTotal Records: " + attendances.size() + "\n\n");
        }
    }

    private void clearForm() {
        txtMemberId.setText("");
        txtAttendanceId.setText("");
        txtOutput.setText("");
        showInstructions();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Checkingui().setVisible(true);
            }
        });
    }
}