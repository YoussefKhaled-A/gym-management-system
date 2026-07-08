package com.gym.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Mainmenugui extends JFrame {

    public Mainmenugui() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Gym Management System - Main Menu");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(240, 240, 240));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBackground(new Color(63, 81, 181));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("GYM MANAGEMENT SYSTEM", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Core Operation Module - Phase 3", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 200, 255));

        JPanel titleContent = new JPanel();
        titleContent.setLayout(new BorderLayout());
        titleContent.setBackground(new Color(63, 81, 181));
        titleContent.add(titleLabel, BorderLayout.CENTER);
        titleContent.add(subtitleLabel, BorderLayout.SOUTH);

        titlePanel.add(titleContent, BorderLayout.CENTER);
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // Menu panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(4, 1, 0, 15));
        menuPanel.setBackground(new Color(240, 240, 240));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Button 1: Book Session
        JButton btnBookSession = createMenuButton(
                "📅 Book Training Session",
                "Book new sessions and save to MongoDB",
                new Color(76, 175, 80)
        );
        btnBookSession.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Booksessiongui().setVisible(true);
            }
        });
        menuPanel.add(btnBookSession);

        // Button 2: Complete/Cancel Session
        JButton btnManageSession = createMenuButton(
                "⚡ Complete/Cancel Session",
                "Manage sessions - Demonstrates State Pattern",
                new Color(33, 150, 243)
        );
        btnManageSession.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CompleteSessionGUI().setVisible(true);
            }
        });
        menuPanel.add(btnManageSession);

        // Button 3: Check In/Out
        JButton btnCheckIn = createMenuButton(
                "✓ Member Check-In/Out",
                "Manage attendance records",
                new Color(255, 152, 0)
        );
        btnCheckIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Checkingui().setVisible(true);
            }
        });
        menuPanel.add(btnCheckIn);

        // Button 4: Exit
        JButton btnExit = createMenuButton(
                "✕ Exit System",
                "Close application",
                new Color(244, 67, 54)
        );
        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                        Mainmenugui.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        menuPanel.add(btnExit);

        mainPanel.add(menuPanel, BorderLayout.CENTER);

        // Footer
        JLabel footerLabel = new JLabel("Youssef Khaled - 235039 | AOOSE Phase 3 | Core Operation", SwingConstants.CENTER);
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        footerLabel.setForeground(Color.GRAY);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createMenuButton(String title, String subtitle, Color backgroundColor) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Title label
        JLabel titleLabel = new JLabel(title, SwingConstants.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        // Subtitle label
        JLabel subtitleLabel = new JLabel(subtitle, SwingConstants.LEFT);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));

        // Panel to hold both labels
        JPanel labelPanel = new JPanel();
        labelPanel.setLayout(new BorderLayout());
        labelPanel.setBackground(backgroundColor);
        labelPanel.add(titleLabel, BorderLayout.NORTH);
        labelPanel.add(subtitleLabel, BorderLayout.CENTER);

        button.add(labelPanel, BorderLayout.CENTER);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });

        return button;
    }

    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Mainmenugui().setVisible(true);
            }
        });
    }
}