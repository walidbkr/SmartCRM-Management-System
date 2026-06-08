package com.smartcrm;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrm extends JFrame {

    private final Color BG_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color PRIMARY_COLOR = Color.decode("#1E3A5F");
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");
    private final Color TEXT_COLOR = Color.decode("#1F2937");
    private final Color SUBTEXT_COLOR = Color.decode("#6B7280");

    public DashboardFrm() {
        initUI();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("SmartCRM Dashboard");
        setSize(1000, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        setContentPane(mainPanel);

        JPanel headerCard = buildHeaderSection();
        JPanel statsPanel = buildStatsSection();
        JPanel bottomPanel = buildBottomSection();

        mainPanel.add(headerCard, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 18));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.add(statsPanel, BorderLayout.NORTH);
        centerPanel.add(bottomPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
    }

    private JPanel buildHeaderSection() {
        JPanel headerCard = createCardPanel();
        headerCard.setLayout(new BoxLayout(headerCard, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("SmartCRM Dashboard");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(PRIMARY_COLOR);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Overview of your client activity and commercial status");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(SUBTEXT_COLOR);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        headerCard.add(lblTitle);
        headerCard.add(Box.createVerticalStrut(6));
        headerCard.add(lblSub);

        return headerCard;
    }

    private JPanel buildStatsSection() {
        ClientDao clientDao = new ClientDao();

        int totalClients = clientDao.getClientCount();
        int interestedClients = clientDao.getInterestedClientCount();
        int customers = clientDao.getCustomerCount();
        int payments = 0;

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 18, 0));
        statsPanel.setBackground(BG_COLOR);

        statsPanel.add(createStatCard(
                "Total Clients",
                String.valueOf(totalClients),
                "/com/smartcrm/images/clients.png",
                new Color(230, 240, 255)
        ));

        statsPanel.add(createStatCard(
                "Interested",
                String.valueOf(interestedClients),
                "/com/smartcrm/images/followup.png",
                new Color(255, 244, 230)
        ));

        statsPanel.add(createStatCard(
                "Customers",
                String.valueOf(customers),
                "/com/smartcrm/images/dashboard.png",
                new Color(235, 247, 235)
        ));

        statsPanel.add(createStatCard(
                "Payments",
                String.valueOf(payments),
                "/com/smartcrm/images/payments.png",
                new Color(243, 238, 255)
        ));

        return statsPanel;
    }

    private JPanel buildBottomSection() {
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 18, 0));
        bottomPanel.setBackground(BG_COLOR);

        JPanel summaryCard = createCardPanel();
        summaryCard.setLayout(new BoxLayout(summaryCard, BoxLayout.Y_AXIS));

        JLabel lblSummary = new JLabel("Business Summary");
        lblSummary.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblSummary.setForeground(TEXT_COLOR);
        lblSummary.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea txtSummary = new JTextArea();
        txtSummary.setText(
                "This dashboard gives you a quick overview of your current CRM activity.\n\n" +
                "• Total Clients shows the number of clients stored in the system.\n" +
                "• Interested shows prospects with status = Interested.\n" +
                "• Customers shows clients with status = Customer.\n" +
                "• Payments is reserved for the next phase of development.\n\n" +
                "Use SmartCRM to organize clients, monitor follow-ups,\n" +
                "and improve your commercial workflow."
        );
        txtSummary.setEditable(false);
        txtSummary.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSummary.setForeground(Color.decode("#374151"));
        txtSummary.setBackground(CARD_COLOR);
        txtSummary.setBorder(null);
        txtSummary.setLineWrap(true);
        txtSummary.setWrapStyleWord(true);

        summaryCard.add(lblSummary);
        summaryCard.add(Box.createVerticalStrut(18));
        summaryCard.add(txtSummary);

        JPanel infoCard = createCardPanel();
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));

        JLabel lblInfo = new JLabel("Status Guide");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblInfo.setForeground(TEXT_COLOR);
        lblInfo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea txtInfo = new JTextArea();
        txtInfo.setText(
                "Recommended status values in SmartCRM:\n\n" +
                "• New        -> newly added client\n" +
                "• Interested -> prospect showing interest\n" +
                "• Customer   -> confirmed client\n\n" +
                "To keep dashboard numbers correct,\n" +
                "make sure client status values are written exactly as above."
        );
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtInfo.setForeground(Color.decode("#374151"));
        txtInfo.setBackground(CARD_COLOR);
        txtInfo.setBorder(null);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);

        infoCard.add(lblInfo);
        infoCard.add(Box.createVerticalStrut(18));
        infoCard.add(txtInfo);

        bottomPanel.add(summaryCard);
        bottomPanel.add(infoCard);

        return bottomPanel;
    }

    private JPanel createStatCard(String title, String value, String iconPath, Color iconBg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(CARD_COLOR);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTitle.setForeground(TEXT_COLOR);

        JPanel iconBox = new JPanel(new BorderLayout());
        iconBox.setPreferredSize(new Dimension(42, 42));
        iconBox.setBackground(iconBg);

        JLabel lblIcon = new JLabel(loadIcon(iconPath, 20, 20));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
        iconBox.add(lblIcon, BorderLayout.CENTER);

        top.add(lblTitle, BorderLayout.WEST);
        top.add(iconBox, BorderLayout.EAST);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblValue.setForeground(Color.decode("#111827"));
        lblValue.setBorder(new EmptyBorder(18, 0, 0, 0));

        card.add(top, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        return card;
    }

    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(22, 22, 22, 22)
        ));
        return panel;
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        java.net.URL imageUrl = getClass().getResource(path);

        if (imageUrl == null) {
            System.out.println("Icon not found: " + path);
            return null;
        }

        ImageIcon originalIcon = new ImageIcon(imageUrl);
        Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrm().setVisible(true));
    }
}