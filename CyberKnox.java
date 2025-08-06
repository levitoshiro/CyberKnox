import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class CyberKnox extends JFrame {
    private JTextArea eventLog;
    private JLabel statusLabel;
    private JButton redTeamAttackButton, vulnerabilityScanButton;
    private final Random random = new Random();

    public CyberKnox() {
        setTitle("CyberGuard AI - Advanced Security Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("🔴 CyberGuard AI - Network Defense Center", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Status and Log Panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Status Panel
        JPanel statusPanel = new JPanel(new GridLayout(1, 1));
        statusLabel = new JLabel("🟢 System Secure", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        statusPanel.add(statusLabel);
        mainPanel.add(statusPanel, BorderLayout.NORTH);

        // Event Log
        eventLog = new JTextArea();
        eventLog.setEditable(false);
        eventLog.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(eventLog);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        redTeamAttackButton = new JButton("🔻 Simulate Red Team Attack");
        redTeamAttackButton.addActionListener(e -> simulateRedTeamAttack());
        buttonPanel.add(redTeamAttackButton);

        JButton intrusionButton = new JButton("🚨 Test Intrusion Detection");
        intrusionButton.addActionListener(e -> detectIntrusion());
        buttonPanel.add(intrusionButton);

        JButton pentestButton = new JButton("🔍 Run Automated Pentest");
        pentestButton.addActionListener(e -> automatedPenTest());
        buttonPanel.add(pentestButton);

        JButton ddosButton = new JButton("🌊 Simulate DDoS Attack");
        ddosButton.addActionListener(e -> simulateDDoS());
        buttonPanel.add(ddosButton);

        vulnerabilityScanButton = new JButton("🔍 Run AI Vulnerability Scan 🔍");
        vulnerabilityScanButton.addActionListener(e -> findNetworkVulnerabilities());
        buttonPanel.add(vulnerabilityScanButton);

        add(buttonPanel, BorderLayout.SOUTH);

        startScheduler();
    }

    private void logEvent(String event) {
        String logMessage = java.time.LocalTime.now() + " - " + event;
        eventLog.append(logMessage + "\n");
        System.out.println("[EVENT] " + logMessage);
    }

    private void detectIntrusion() {
        logEvent("🚨 Intrusion Alert: Suspicious network activity detected!");
        statusLabel.setText("🟠 Alert: Suspicious Activity Detected");
    }

    private void automatedPenTest() {
        logEvent("🔍 Pentest Alert: System vulnerability detected!");
        statusLabel.setText("🟠 Warning: Security Vulnerability Found");
    }

    private void simulateDDoS() {
        logEvent("🌊 DDoS Alert: High traffic spike detected!");
        statusLabel.setText("🔴 Critical: Potential DDoS Attack!");
    }

    private void simulateRedTeamAttack() {
        String[] attackTypes = {"Privilege Escalation", "SQL Injection", "Zero-Day Exploit", "Phishing Attack"};
        String attack = attackTypes[random.nextInt(attackTypes.length)];
        logEvent("🔻 Red Team Attack: Simulated " + attack + " executed!");
        statusLabel.setText("🔴 Critical: Red Team Attack Simulated");
    }

    private void findNetworkVulnerabilities() {
        logEvent("🔍 Running AI-driven network vulnerability scan...");
        statusLabel.setText("🟠 Scanning: AI-based vulnerability detection in progress");
    }

    private void startScheduler() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);
        scheduler.scheduleAtFixedRate(this::detectIntrusion, 0, 5, TimeUnit.SECONDS);
        scheduler.scheduleAtFixedRate(this::automatedPenTest, 0, 10, TimeUnit.SECONDS);
        scheduler.scheduleAtFixedRate(this::simulateDDoS, 0, 30, TimeUnit.SECONDS);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CyberKnox app = new CyberKnox();
            app.setVisible(true);
        });
    }
}