package com.smartcrm;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrm extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JLabel lblPageTitle;

    private JButton btnDashboard;
    private JButton btnClients;
    private JButton btnFollowUp;
    private JButton btnPayments;
    private JButton btnAbout;
    private JButton btnLogout;

    private final Color SIDEBAR_COLOR = Color.decode("#1E3A5F");
    private final Color SIDEBAR_HOVER = Color.decode("#2A4A73");
    private final Color ACTIVE_COLOR = Color.decode("#2F6FED");
    private final Color BACKGROUND_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_DARK = Color.decode("#1F2937");
    private final Color TEXT_LIGHT = Color.WHITE;
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");

    public MainFrm() {
        initUI();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("SmartCRM - Main Interface");
        setSize(1250, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        setContentPane(mainPanel);

        JPanel sidebarPanel = buildSidebar();
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(BACKGROUND_COLOR);

        JPanel headerPanel = buildHeader();
        JPanel bodyPanel = buildBody();

        rightPanel.add(headerPanel, BorderLayout.NORTH);
        rightPanel.add(bodyPanel, BorderLayout.CENTER);

        mainPanel.add(sidebarPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        showPage("dashboard", "Dashboard");
        setActiveButton(btnDashboard);
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(SIDEBAR_COLOR);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(new EmptyBorder(25, 20, 20, 20));

        JLabel lblLogo = new JLabel("SmartCRM");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblLogo.setForeground(TEXT_LIGHT);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Business Manager");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(220, 230, 240));
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        topPanel.add(lblLogo);
        topPanel.add(Box.createVerticalStrut(6));
        topPanel.add(lblSub);
        topPanel.add(Box.createVerticalStrut(25));

        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(SIDEBAR_COLOR);
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(new EmptyBorder(10, 12, 10, 12));

        btnDashboard = createSidebarButton("Dashboard", "/com/smartcrm/images/dashboard.png");
        btnClients = createSidebarButton("Clients", "/com/smartcrm/images/clients.png");
        btnFollowUp = createSidebarButton("Follow-Ups", "/com/smartcrm/images/followup.png");
        btnPayments = createSidebarButton("Payments", "/com/smartcrm/images/payments.png");
        btnAbout = createSidebarButton("About", "/com/smartcrm/images/about.png");

        btnDashboard.addActionListener(e -> {
            showPage("dashboard", "Dashboard");
            setActiveButton(btnDashboard);
        });

        btnClients.addActionListener(e -> {
            showPage("clients", "Clients");
            setActiveButton(btnClients);
        });

        btnFollowUp.addActionListener(e -> {
            showPage("followup", "Follow-Ups");
            setActiveButton(btnFollowUp);
        });

        btnPayments.addActionListener(e -> {

            setActiveButton(btnPayments);

            AddPaymentFrm paymentFrm = new AddPaymentFrm();
            paymentFrm.setVisible(true);

        });

        btnAbout.addActionListener(e -> {
            showPage("about", "About");
            setActiveButton(btnAbout);
        });

        menuPanel.add(btnDashboard);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnClients);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnFollowUp);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnPayments);
        menuPanel.add(Box.createVerticalStrut(10));
        menuPanel.add(btnAbout);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(SIDEBAR_COLOR);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(new EmptyBorder(10, 12, 20, 12));

        btnLogout = createSidebarButton("Logout", "/com/smartcrm/images/logout.png");
        btnLogout.addActionListener(e -> logout());

        bottomPanel.add(btnLogout);

        sidebar.add(topPanel, BorderLayout.NORTH);
        sidebar.add(menuPanel, BorderLayout.CENTER);
        sidebar.add(bottomPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(0, 75));
        header.setBackground(CARD_COLOR);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        lblPageTitle = new JLabel("Dashboard");
        lblPageTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblPageTitle.setForeground(TEXT_DARK);
        lblPageTitle.setBorder(new EmptyBorder(0, 25, 0, 0));

        JLabel lblWelcome = new JLabel("Welcome, Admin");
        lblWelcome.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblWelcome.setForeground(Color.decode("#6B7280"));
        lblWelcome.setBorder(new EmptyBorder(0, 0, 0, 25));

        header.add(lblPageTitle, BorderLayout.WEST);
        header.add(lblWelcome, BorderLayout.EAST);

        return header;
    }

    private JPanel buildBody() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        contentPanel.add(buildDashboardPanel(), "dashboard");
        contentPanel.add(buildClientsPanel(), "clients");
        contentPanel.add(buildFollowUpPanel(), "followup");
        contentPanel.add(buildPaymentsPanel(), "payments");
        contentPanel.add(buildAboutPanel(), "about");

        return contentPanel;
    }

    private JPanel buildDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(BACKGROUND_COLOR);

        ClientDao clientDao = new ClientDao();

        int totalClients = clientDao.getClientCount();
        int interestedClients = clientDao.getInterestedClientCount();
        int customers = clientDao.getCustomerCount();

        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 18, 0));
        cardsPanel.setBackground(BACKGROUND_COLOR);

        cardsPanel.add(createStatCard("Total Clients", String.valueOf(totalClients), "/com/smartcrm/images/clients.png", new Color(230, 240, 255)));
        cardsPanel.add(createStatCard("Interested", String.valueOf(interestedClients), "/com/smartcrm/images/followup.png", new Color(255, 244, 230)));
        cardsPanel.add(createStatCard("Customers", String.valueOf(customers), "/com/smartcrm/images/dashboard.png", new Color(235, 247, 235)));
        cardsPanel.add(createStatCard("Payments", "0", "/com/smartcrm/images/payments.png", new Color(243, 238, 255)));

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 18, 0));
        bottomPanel.setBackground(BACKGROUND_COLOR);

        JPanel quickActions = createCardPanel();
        quickActions.setLayout(new BoxLayout(quickActions, BoxLayout.Y_AXIS));

        JLabel lblQuick = new JLabel("Quick Actions");
        lblQuick.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblQuick.setForeground(TEXT_DARK);
        lblQuick.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnOpenDashboard = createActionButton("Open Dashboard Window", "/com/smartcrm/images/dashboard.png");
        JButton btnAddClient = createActionButton("Add New Client", "/com/smartcrm/images/add-client.png");
        JButton btnManageClients = createActionButton("Manage Clients", "/com/smartcrm/images/manage-clients.png");
        JButton btnAddFollowUp = createActionButton("Add Follow-Up", "/com/smartcrm/images/add-followup.png");

        btnOpenDashboard.addActionListener(e -> new DashboardFrm().setVisible(true));
        btnAddClient.addActionListener(e -> new AddClientFrm().setVisible(true));
        btnManageClients.addActionListener(e -> new ManageClientFrm().setVisible(true));
        btnAddFollowUp.addActionListener(e -> new AddFollowUpFrm().setVisible(true));

        quickActions.add(lblQuick);
        quickActions.add(Box.createVerticalStrut(18));
        quickActions.add(btnOpenDashboard);
        quickActions.add(Box.createVerticalStrut(12));
        quickActions.add(btnAddClient);
        quickActions.add(Box.createVerticalStrut(12));
        quickActions.add(btnManageClients);
        quickActions.add(Box.createVerticalStrut(12));
        quickActions.add(btnAddFollowUp);

        JPanel summaryPanel = createCardPanel();
        summaryPanel.setLayout(new BoxLayout(summaryPanel, BoxLayout.Y_AXIS));

        JLabel lblSummary = new JLabel("Business Summary");
        lblSummary.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblSummary.setForeground(TEXT_DARK);
        lblSummary.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea txtSummary = new JTextArea();
        txtSummary.setText(
                "SmartCRM helps you organize clients, monitor follow-ups,\n" +
                "track opportunities, and manage commercial activity in one place.\n\n" +
                "Use the sidebar to navigate between modules.\n" +
                "You can add new clients, manage follow-ups, and monitor payments."
        );
        txtSummary.setEditable(false);
        txtSummary.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtSummary.setForeground(Color.decode("#374151"));
        txtSummary.setBackground(CARD_COLOR);
        txtSummary.setBorder(null);
        txtSummary.setLineWrap(true);
        txtSummary.setWrapStyleWord(true);

        summaryPanel.add(lblSummary);
        summaryPanel.add(Box.createVerticalStrut(18));
        summaryPanel.add(txtSummary);

        bottomPanel.add(quickActions);
        bottomPanel.add(summaryPanel);

        panel.add(cardsPanel, BorderLayout.NORTH);
        panel.add(bottomPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildClientsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(BACKGROUND_COLOR);

        JPanel topCard = createCardPanel();
        topCard.setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Client Management");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(TEXT_DARK);

        JLabel lblDesc = new JLabel("Add new clients or manage existing clients from here.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(Color.decode("#6B7280"));

        JPanel titleBox = new JPanel();
        titleBox.setBackground(CARD_COLOR);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.add(lblTitle);
        titleBox.add(Box.createVerticalStrut(6));
        titleBox.add(lblDesc);

        topCard.add(titleBox, BorderLayout.WEST);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonsPanel.setBackground(CARD_COLOR);

        JButton btnAddClient = createActionButton("Add Client", "/com/smartcrm/images/add-client.png");
        JButton btnManageClients = createActionButton("Manage Clients", "/com/smartcrm/images/manage-clients.png");

        btnAddClient.addActionListener(e -> new AddClientFrm().setVisible(true));
        btnManageClients.addActionListener(e -> new ManageClientFrm().setVisible(true));

        buttonsPanel.add(btnAddClient);
        buttonsPanel.add(btnManageClients);

        topCard.add(buttonsPanel, BorderLayout.EAST);

        JPanel infoCard = createCardPanel();
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));

        JLabel lblInfo = new JLabel("What you can do here");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblInfo.setForeground(TEXT_DARK);

        JTextArea txtInfo = new JTextArea();
        txtInfo.setText(
                "• Add a new client with full information.\n" +
                "• Manage client records in a searchable table.\n" +
                "• Update, delete, and review customer details.\n" +
                "• Organize status, source, and notes clearly."
        );
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtInfo.setBackground(CARD_COLOR);
        txtInfo.setBorder(null);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);

        infoCard.add(lblInfo);
        infoCard.add(Box.createVerticalStrut(15));
        infoCard.add(txtInfo);

        panel.add(topCard, BorderLayout.NORTH);
        panel.add(infoCard, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildFollowUpPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(BACKGROUND_COLOR);

        JPanel topCard = createCardPanel();
        topCard.setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Follow-Up Management");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(TEXT_DARK);

        JLabel lblDesc = new JLabel("Track calls, meetings, emails, and next actions.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(Color.decode("#6B7280"));

        JPanel titleBox = new JPanel();
        titleBox.setBackground(CARD_COLOR);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.add(lblTitle);
        titleBox.add(Box.createVerticalStrut(6));
        titleBox.add(lblDesc);

        topCard.add(titleBox, BorderLayout.WEST);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonsPanel.setBackground(CARD_COLOR);

        JButton btnAddFollowUp = createActionButton("Add Follow-Up", "/com/smartcrm/images/add-followup.png");
        JButton btnManageFollowUp = createActionButton("Manage Follow-Ups", "/com/smartcrm/images/followup.png");

        btnAddFollowUp.addActionListener(e -> new AddFollowUpFrm().setVisible(true));
        btnManageFollowUp.addActionListener(e -> new ManageFollowUpFrm().setVisible(true));

        buttonsPanel.add(btnAddFollowUp);
        buttonsPanel.add(btnManageFollowUp);

        topCard.add(buttonsPanel, BorderLayout.EAST);

        JPanel infoCard = createCardPanel();
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));

        JLabel lblInfo = new JLabel("Follow-Up Overview");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblInfo.setForeground(TEXT_DARK);

        JTextArea txtInfo = new JTextArea();
        txtInfo.setText(
                "• Record every interaction with your clients.\n" +
                "• Keep communication history organized.\n" +
                "• Define next actions for each prospect.\n" +
                "• Improve commercial follow-up and avoid losing opportunities."
        );
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtInfo.setBackground(CARD_COLOR);
        txtInfo.setBorder(null);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);

        infoCard.add(lblInfo);
        infoCard.add(Box.createVerticalStrut(15));
        infoCard.add(txtInfo);

        panel.add(topCard, BorderLayout.NORTH);
        panel.add(infoCard, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildPaymentsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(BACKGROUND_COLOR);

        JPanel paymentsCard = createCardPanel();
        paymentsCard.setLayout(new BoxLayout(paymentsCard, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("Payments Module");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(TEXT_DARK);

        JLabel lblSub = new JLabel("This section is ready for the next phase of development.");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(Color.decode("#6B7280"));

        JTextArea txtInfo = new JTextArea();
        txtInfo.setText(
                "Planned features:\n\n" +
                "• Track client payments\n" +
                "• Record amount, date, and payment method\n" +
                "• Attach payment proof or cheque image\n" +
                "• Monitor paid and pending payments\n" +
                "• Create a professional commercial overview"
        );
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtInfo.setBackground(CARD_COLOR);
        txtInfo.setBorder(null);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);

        paymentsCard.add(lblTitle);
        paymentsCard.add(Box.createVerticalStrut(6));
        paymentsCard.add(lblSub);
        paymentsCard.add(Box.createVerticalStrut(18));
        paymentsCard.add(txtInfo);

        panel.add(paymentsCard, BorderLayout.NORTH);

        return panel;
    }

    private JPanel buildAboutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);

        JPanel aboutCard = createCardPanel();
        aboutCard.setLayout(new BoxLayout(aboutCard, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("About SmartCRM");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(TEXT_DARK);

        JTextArea txtAbout = new JTextArea();
        txtAbout.setText(
                "SmartCRM is a Customer Relationship Management System designed\n" +
                "to help businesses organize clients, monitor interactions, and\n" +
                "improve commercial follow-up.\n\n" +
                "Current modules:\n" +
                "• Login\n" +
                "• Dashboard\n" +
                "• Client Management\n" +
                "• Follow-Up Management\n" +
                "• Payments (next phase)\n\n" +
                "Version: 1.0"
        );
        txtAbout.setEditable(false);
        txtAbout.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtAbout.setBackground(CARD_COLOR);
        txtAbout.setBorder(null);
        txtAbout.setLineWrap(true);
        txtAbout.setWrapStyleWord(true);

        aboutCard.add(lblTitle);
        aboutCard.add(Box.createVerticalStrut(20));
        aboutCard.add(txtAbout);

        panel.add(aboutCard, BorderLayout.NORTH);

        return panel;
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
        lblTitle.setForeground(TEXT_DARK);

        JPanel iconBox = new JPanel(new BorderLayout());
        iconBox.setPreferredSize(new Dimension(42, 42));
        iconBox.setBackground(iconBg);

        JLabel lblIcon = new JLabel(loadIcon(iconPath, 20, 20));
        lblIcon.setHorizontalAlignment(SwingConstants.CENTER);
        iconBox.add(lblIcon, BorderLayout.CENTER);

        top.add(lblTitle, BorderLayout.WEST);
        top.add(iconBox, BorderLayout.EAST);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 28));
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

    private JButton createActionButton(String text, String iconPath) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(ACTIVE_COLOR);
        button.setForeground(TEXT_LIGHT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 42));
        button.setMaximumSize(new Dimension(260, 42));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(10);
        button.setBorder(new EmptyBorder(0, 16, 0, 0));

        if (iconPath != null) {
            button.setIcon(loadIcon(iconPath, 16, 16));
        }

        return button;
    }

    private JButton createSidebarButton(String text, String iconPath) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(TEXT_LIGHT);
        button.setBackground(SIDEBAR_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 46));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        button.setBorder(new EmptyBorder(10, 14, 10, 10));

        if (iconPath != null) {
            button.setIcon(loadIcon(iconPath, 18, 18));
            button.setIconTextGap(12);
        }

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button != getActiveButton()) {
                    button.setBackground(SIDEBAR_HOVER);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (button != getActiveButton()) {
                    button.setBackground(SIDEBAR_COLOR);
                }
            }
        });

        return button;
    }

    private void setActiveButton(JButton activeButton) {
        JButton[] buttons = {btnDashboard, btnClients, btnFollowUp, btnPayments, btnAbout, btnLogout};

        for (JButton button : buttons) {
            if (button == null) {
                continue;
            }

            if (button == activeButton && button != btnLogout) {
                button.setBackground(ACTIVE_COLOR);
            } else if (button != btnLogout) {
                button.setBackground(SIDEBAR_COLOR);
            }
        }
    }

    private JButton getActiveButton() {
        JButton[] buttons = {btnDashboard, btnClients, btnFollowUp, btnPayments, btnAbout};

        for (JButton button : buttons) {
            if (button != null && button.getBackground().equals(ACTIVE_COLOR)) {
                return button;
            }
        }
        return null;
    }

    private void showPage(String cardName, String title) {
        if ("dashboard".equals(cardName)) {
            refreshDashboard();
        }
        cardLayout.show(contentPanel, cardName);
        lblPageTitle.setText(title);
    }

    private void refreshDashboard() {
        contentPanel.remove(0);
        contentPanel.add(buildDashboardPanel(), "dashboard", 0);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Do you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrm().setVisible(true);
            dispose();
        }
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
        SwingUtilities.invokeLater(() -> new MainFrm().setVisible(true));
    }
}