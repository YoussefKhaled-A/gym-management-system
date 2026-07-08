package com.gym.gui;

import com.gym.model.Session;
import com.gym.rmi.SessionServiceInterface;

import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Date;

/**
 * Book Session GUI - RMI VERSION
 * 
 * This GUI connects to the RMI server and calls remote methods.
 * Sessions are processed on the SERVER, not locally!
 * 
 * IMPORTANT: Run GymManagementServer FIRST before running this!
 */
public class BookSessionGUI_RMI extends JFrame {
    
    // GUI Components
    private JTextField txtMemberId;
    private JTextField txtTrainerId;
    private JTextField txtDate;
    private JTextField txtStartTime;
    private JTextField txtEndTime;
    private JButton btnBook;
    private JButton btnClear;
    private JButton btnViewAll;
    private JTextArea txtOutput;
    
    // RMI: Remote reference to SessionService (on server)
    private SessionServiceInterface sessionService;
    private Registry registry;
    
    public BookSessionGUI_RMI() {
        connectToRMIServer(); // Connect to RMI server
        initComponents();     // Initialize GUI
    }
    
    /**
     * Connect to RMI Server
     * Gets remote reference to SessionService
     */
    private void connectToRMIServer() {
        try {
            System.out.println("Connecting to RMI Server...");
            
            // Step 1: Get RMI Registry (connect to server on localhost:1099)
            // For remote server, use: LocateRegistry.getRegistry("SERVER_IP", 1099)
            registry = LocateRegistry.getRegistry("localhost", 1099);
            
            // Step 2: Look up the SessionService by name
            sessionService = (SessionServiceInterface) registry.lookup("SessionService");
            
            System.out.println("✓ Connected to RMI Server successfully!");
            
        } catch (Exception e) {
            System.err.println("✗ Failed to connect to RMI Server!");
            System.err.println("Make sure GymManagementServer is running first.");
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(this,
                "Failed to connect to RMI server!\n\n" +
                "Make sure you:\n" +
                "1. Started GymManagementServer first\n" +
                "2. Server is running on localhost:1099\n\n" +
                "Error: " + e.getMessage(),
                "RMI Connection Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void initComponents() {
        setTitle("Book Training Session (RMI Version) - Client GUI");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(33, 150, 243));
        JLabel titleLabel = new JLabel("📅 Book Training Session (RMI)");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Member ID
        formPanel.add(new JLabel("Member ID:"));
        txtMemberId = new JTextField("M001");
        formPanel.add(txtMemberId);
        
        // Trainer ID
        formPanel.add(new JLabel("Trainer ID:"));
        txtTrainerId = new JTextField("T001");
        formPanel.add(txtTrainerId);
        
        // Date
        formPanel.add(new JLabel("Date:"));
        txtDate = new JTextField(new Date().toString());
        txtDate.setEnabled(false);
        txtDate.setBackground(new Color(240, 240, 240));
        formPanel.add(txtDate);
        
        // Start Time
        formPanel.add(new JLabel("Start Time:"));
        txtStartTime = new JTextField("10:00");
        formPanel.add(txtStartTime);
        
        // End Time
        formPanel.add(new JLabel("End Time:"));
        txtEndTime = new JTextField("11:00");
        formPanel.add(txtEndTime);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        btnBook = new JButton("📋 Book Session (RMI)");
        btnBook.setFont(new Font("Arial", Font.BOLD, 14));
        btnBook.setBackground(new Color(76, 175, 80));
        btnBook.setForeground(Color.WHITE);
        btnBook.setFocusPainted(false);
        btnBook.setBorderPainted(false);
        btnBook.setPreferredSize(new Dimension(180, 40));
        btnBook.addActionListener(e -> bookSession());
        buttonPanel.add(btnBook);
        
        btnViewAll = new JButton("📊 View All Sessions");
        btnViewAll.setFont(new Font("Arial", Font.BOLD, 14));
        btnViewAll.setBackground(new Color(33, 150, 243));
        btnViewAll.setForeground(Color.WHITE);
        btnViewAll.setFocusPainted(false);
        btnViewAll.setBorderPainted(false);
        btnViewAll.setPreferredSize(new Dimension(180, 40));
        btnViewAll.addActionListener(e -> viewAllSessions());
        buttonPanel.add(btnViewAll);
        
        btnClear = new JButton("🗑️ Clear");
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setPreferredSize(new Dimension(120, 40));
        btnClear.addActionListener(e -> clearForm());
        buttonPanel.add(btnClear);
        
        // Output panel
        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Server Response"));
        outputPanel.setBackground(new Color(245, 245, 245));
        
        txtOutput = new JTextArea(10, 50);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtOutput.setBackground(new Color(40, 44, 52));
        txtOutput.setForeground(new Color(171, 178, 191));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout(10, 10));
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(outputPanel, BorderLayout.CENTER);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Show connection status
        if (sessionService != null) {
            txtOutput.append("✓ Connected to RMI Server\n");
            txtOutput.append("✓ Ready to book sessions remotely!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
        } else {
            txtOutput.append("✗ NOT CONNECTED to RMI Server\n");
            txtOutput.append("✗ Please start GymManagementServer first\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
            btnBook.setEnabled(false);
            btnViewAll.setEnabled(false);
        }
    }
    
    /**
     * Book session using RMI
     * ⭐ THIS IS WHERE THE MAGIC HAPPENS! ⭐
     * This method executes on the SERVER, not locally!
     */
    private void bookSession() {
        try {
            if (sessionService == null) {
                JOptionPane.showMessageDialog(this,
                    "Not connected to server!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get input values
            String memberId = txtMemberId.getText().trim();
            String trainerId = txtTrainerId.getText().trim();
            String startTime = txtStartTime.getText().trim();
            String endTime = txtEndTime.getText().trim();
            
            if (memberId.isEmpty() || trainerId.isEmpty() || 
                startTime.isEmpty() || endTime.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill all fields!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Date date = new Date();
            
            // ⭐⭐⭐ RMI CALL! ⭐⭐⭐
            // This method executes on the SERVER!
            Session session = sessionService.bookSession(
                memberId, trainerId, date, startTime, endTime);
            
            // Display result
            txtOutput.append("✓ SESSION BOOKED VIA RMI!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            txtOutput.append("Session ID: " + session.getSessionId() + "\n");
            txtOutput.append("Member ID: " + session.getMemberId() + "\n");
            txtOutput.append("Trainer ID: " + session.getTrainerId() + "\n");
            txtOutput.append("Time: " + session.getStartTime() + " - " + 
                           session.getEndTime() + "\n");
            txtOutput.append("State: " + session.getStateName() + "\n");
            txtOutput.append("✓ Processed on SERVER!\n");
            txtOutput.append("✓ Saved to database on SERVER!\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
            
            JOptionPane.showMessageDialog(this,
                "Session booked successfully via RMI!\n\n" +
                "Session ID: " + session.getSessionId(),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            txtOutput.append("✗ RMI ERROR: " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, 
                "RMI Error: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    /**
     * View all sessions from server
     */
    private void viewAllSessions() {
        try {
            if (sessionService == null) {
                JOptionPane.showMessageDialog(this,
                    "Not connected to server!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // ⭐ RMI CALL - Get all sessions from server
            var sessions = sessionService.getAllSessions();
            
            txtOutput.append("📊 ALL SESSIONS FROM SERVER:\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            
            if (sessions.isEmpty()) {
                txtOutput.append("No sessions found.\n");
            } else {
                for (Session s : sessions) {
                    txtOutput.append(String.format("• %s - Member: %s, Trainer: %s, State: %s\n",
                        s.getSessionId(), s.getMemberId(), s.getTrainerId(), s.getStateName()));
                }
            }
            
            txtOutput.append("Total: " + sessions.size() + " sessions\n");
            txtOutput.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
            
        } catch (Exception ex) {
            txtOutput.append("✗ Error getting sessions: " + ex.getMessage() + "\n\n");
            ex.printStackTrace();
        }
    }
    
    private void clearForm() {
        txtMemberId.setText("");
        txtTrainerId.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");
        txtOutput.setText("");
        
        if (sessionService != null) {
            txtOutput.append("✓ Connected to RMI Server\n");
            txtOutput.append("Ready to book sessions!\n\n");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BookSessionGUI_RMI().setVisible(true);
        });
    }
}
