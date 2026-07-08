package com.gym.gui;

import com.gym.model.Session;
import com.gym.service.SessionService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Booksessiongui extends JFrame {
    private JTextField txtMemberId;
    private JTextField txtTrainerId;
    private JTextField txtDate;
    private JTextField txtStartTime;
    private JTextField txtEndTime;
    private JButton btnBook;
    private JTextArea txtOutput;
    private JButton btnClear;

    private SessionService sessionService;

    public Booksessiongui() {
        sessionService = new SessionService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Book Training Session");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Book Training Session", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("Member ID:"));
        txtMemberId = new JTextField("M001");
        formPanel.add(txtMemberId);

        formPanel.add(new JLabel("Trainer ID:"));
        txtTrainerId = new JTextField("T001");
        formPanel.add(txtTrainerId);

        formPanel.add(new JLabel("Date (today):"));
        txtDate = new JTextField(new Date().toString());
        txtDate.setEnabled(false);
        formPanel.add(txtDate);

        formPanel.add(new JLabel("Start Time:"));
        txtStartTime = new JTextField("10:00");
        formPanel.add(txtStartTime);

        formPanel.add(new JLabel("End Time:"));
        txtEndTime = new JTextField("11:00");
        formPanel.add(txtEndTime);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        btnBook = new JButton("Book Session");
        btnBook.setFont(new Font("Arial", Font.BOLD, 14));
        btnBook.setBackground(new Color(76, 175, 80));
        btnBook.setForeground(Color.GREEN);
        btnBook.setFocusPainted(false);
        btnBook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookSession();
            }
        });
        buttonPanel.add(btnBook);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Output area
        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output"));

        txtOutput = new JTextArea(8, 40);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        outputPanel.add(scrollPane, BorderLayout.CENTER);

        // Add output panel to a container
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(outputPanel, BorderLayout.CENTER);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void bookSession() {
        try {
            String memberId = txtMemberId.getText().trim();
            String trainerId = txtTrainerId.getText().trim();
            String startTime = txtStartTime.getText().trim();
            String endTime = txtEndTime.getText().trim();

            if (memberId.isEmpty() || trainerId.isEmpty() || startTime.isEmpty() || endTime.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date date = new Date();
            Session session = sessionService.bookSession(memberId, trainerId, date, startTime, endTime);

            txtOutput.append("✓ SESSION BOOKED SUCCESSFULLY!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Session ID: " + session.getSessionId() + "\n");
            txtOutput.append("Member ID: " + session.getMemberId() + "\n");
            txtOutput.append("Trainer ID: " + session.getTrainerId() + "\n");
            txtOutput.append("Time: " + session.getStartTime() + " - " + session.getEndTime() + "\n");
            txtOutput.append("State: " + session.getStateName() + "\n");
            txtOutput.append("✓ Saved to MongoDB!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            JOptionPane.showMessageDialog(this,
                    "Session booked successfully!\nSession ID: " + session.getSessionId(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            txtOutput.append("✗ ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtMemberId.setText("");
        txtTrainerId.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");
        txtOutput.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Booksessiongui().setVisible(true);
            }
        });
    }
}