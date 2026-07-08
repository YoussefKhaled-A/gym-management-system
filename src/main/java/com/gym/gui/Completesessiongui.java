package com.gym.gui;

import com.gym.model.Session;
import com.gym.service.SessionService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

class CompleteSessionGUI extends JFrame {
    private JTextField txtSessionId;
    private JButton btnComplete;
    private JButton btnCancel;
    private JButton btnViewAll;
    private JTextArea txtOutput;
    private JButton btnClear;

    private SessionService sessionService;

    public CompleteSessionGUI() {
        sessionService = new SessionService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Complete/Cancel Session - State Pattern Demo");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Session Management - State Pattern", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Session ID"));

        formPanel.add(new JLabel("Enter Session ID:"));
        txtSessionId = new JTextField(30);
        formPanel.add(txtSessionId);

        mainPanel.add(formPanel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnComplete = new JButton("✓ Mark Completed");
        btnComplete.setFont(new Font("Arial", Font.BOLD, 14));
        btnComplete.setBackground(new Color(76, 175, 80));
        btnComplete.setForeground(Color.GREEN);
        btnComplete.setFocusPainted(false);
        btnComplete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                completeSession();
            }
        });
        buttonPanel.add(btnComplete);

        btnCancel = new JButton("✗ Cancel Session");
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setBackground(new Color(244, 67, 54));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelSession();
            }
        });
        buttonPanel.add(btnCancel);

        btnViewAll = new JButton("📋 View All Sessions");
        btnViewAll.setFont(new Font("Arial", Font.BOLD, 14));
        btnViewAll.setBackground(new Color(33, 150, 243));
        btnViewAll.setForeground(Color.WHITE);
        btnViewAll.setFocusPainted(false);
        btnViewAll.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllSessions();
            }
        });
        buttonPanel.add(btnViewAll);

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
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output / Session List"));

        txtOutput = new JTextArea(20, 60);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        outputPanel.add(scrollPane, BorderLayout.CENTER);

        // Combine button and output panels
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(buttonPanel, BorderLayout.NORTH);
        centerPanel.add(outputPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Show instructions on load
        showInstructions();
    }

    private void showInstructions() {
        txtOutput.append("=== STATE PATTERN DEMONSTRATION ===\n\n");
        txtOutput.append("Instructions:\n");
        txtOutput.append("1. Click 'View All Sessions' to see available sessions\n");
        txtOutput.append("2. Copy a Session ID from the list\n");
        txtOutput.append("3. Paste it in the field above\n");
        txtOutput.append("4. Try 'Mark Completed' or 'Cancel Session'\n");
        txtOutput.append("5. Try completing an already completed session (will fail - State Pattern!)\n\n");
        txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
    }

    private void completeSession() {
        try {
            String sessionId = txtSessionId.getText().trim();

            if (sessionId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Session ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Session session = sessionService.findSessionById(sessionId);
            if (session == null) {
                txtOutput.append("✗ ERROR: Session not found: " + sessionId + "\n\n");
                JOptionPane.showMessageDialog(this, "Session not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            txtOutput.append("Attempting to complete session...\n");
            txtOutput.append("Current State: " + session.getStateName() + "\n");

            sessionService.markSessionCompleted(sessionId);

            // Refresh session from DB
            session = sessionService.findSessionById(sessionId);

            txtOutput.append("✓ SESSION COMPLETED SUCCESSFULLY!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Session ID: " + session.getSessionId() + "\n");
            txtOutput.append("New State: " + session.getStateName() + "\n");
            txtOutput.append("✓ State changed: BOOKED → COMPLETED\n");
            txtOutput.append("✓ Updated in MongoDB!\n");
            txtOutput.append("✓ Attendance automatically recorded!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            JOptionPane.showMessageDialog(this,
                    "Session completed successfully!\nState: " + session.getStateName(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IllegalStateException ex) {
            txtOutput.append("✗ STATE PATTERN ERROR (Expected): " + ex.getMessage() + "\n");
            txtOutput.append("  → This demonstrates the State Pattern working correctly!\n");
            txtOutput.append("  → COMPLETED/CANCELLED sessions cannot be modified\n\n");
            JOptionPane.showMessageDialog(this,
                    "State Pattern Rule Enforced:\n" + ex.getMessage(),
                    "Cannot Complete",
                    JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelSession() {
        try {
            String sessionId = txtSessionId.getText().trim();

            if (sessionId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Session ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Session session = sessionService.findSessionById(sessionId);
            if (session == null) {
                txtOutput.append("✗ ERROR: Session not found: " + sessionId + "\n\n");
                JOptionPane.showMessageDialog(this, "Session not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            txtOutput.append("Attempting to cancel session...\n");
            txtOutput.append("Current State: " + session.getStateName() + "\n");

            sessionService.cancelSession(sessionId);

            // Refresh session from DB
            session = sessionService.findSessionById(sessionId);

            txtOutput.append("✓ SESSION CANCELLED SUCCESSFULLY!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Session ID: " + session.getSessionId() + "\n");
            txtOutput.append("New State: " + session.getStateName() + "\n");
            txtOutput.append("✓ State changed: BOOKED → CANCELLED\n");
            txtOutput.append("✓ Updated in MongoDB!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            JOptionPane.showMessageDialog(this,
                    "Session cancelled successfully!\nState: " + session.getStateName(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IllegalStateException ex) {
            txtOutput.append("✗ STATE PATTERN ERROR (Expected): " + ex.getMessage() + "\n");
            txtOutput.append("  → This demonstrates the State Pattern working correctly!\n\n");
            JOptionPane.showMessageDialog(this,
                    "State Pattern Rule Enforced:\n" + ex.getMessage(),
                    "Cannot Cancel",
                    JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewAllSessions() {
        try {
            List<Session> sessions = sessionService.getAllSessions();

            txtOutput.append("=== ALL SESSIONS FROM MONGODB ===\n\n");

            if (sessions.isEmpty()) {
                txtOutput.append("No sessions found. Book a session first!\n\n");
            } else {
                int count = 1;
                for (Session session : sessions) {
                    txtOutput.append(count++ + ". Session ID: " + session.getSessionId() + "\n");
                    txtOutput.append("   Member: " + session.getMemberId() + " | Trainer: " + session.getTrainerId() + "\n");
                    txtOutput.append("   Time: " + session.getStartTime() + " - " + session.getEndTime() + "\n");
                    txtOutput.append("   State: " + session.getStateName() + "\n");
                    txtOutput.append("   ─────────────────────────────────────\n");
                }
                txtOutput.append("\nTotal Sessions: " + sessions.size() + "\n\n");
            }

        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
        }
    }

    private void clearForm() {
        txtSessionId.setText("");
        txtOutput.setText("");
        showInstructions();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CompleteSessionGUI().setVisible(true);
            }
        });
    }
}