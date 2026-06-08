package com.smartcrm;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.sql.ResultSet;

public class AddFollowUpFrm extends JFrame {

    private JComboBox<String> clientComboBox;
    private JTextField followUpDateTxt;
    private JComboBox<String> followUpTypeComboBox;
    private JTextArea detailsTxt;
    private JTextField nextActionTxt;

    private JButton addBtn;
    private JButton resetBtn;

    private final Color BG_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color PRIMARY_COLOR = Color.decode("#1E3A5F");
    private final Color ACCENT_COLOR = Color.decode("#2F6FED");
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");
    private final Color TEXT_COLOR = Color.decode("#1F2937");
    private final Color SUBTEXT_COLOR = Color.decode("#6B7280");

    public AddFollowUpFrm() {
        initUI();
        fillClientComboBox();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Add Follow-Up");
        setSize(760, 690);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);
        setContentPane(mainPanel);

        JPanel cardPanel = new JPanel(null);
        cardPanel.setPreferredSize(new Dimension(620, 590));
        cardPanel.setBackground(CARD_COLOR);
        cardPanel.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(0, 0, 0, 0)
        ));

        JLabel lblTitle = new JLabel("Add New Follow-Up", SwingConstants.CENTER);
        lblTitle.setBounds(130, 25, 360, 40);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(PRIMARY_COLOR);

        JLabel lblSubtitle = new JLabel("Create a new follow-up record for a client", SwingConstants.CENTER);
        lblSubtitle.setBounds(120, 65, 380, 22);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(SUBTEXT_COLOR);

        JLabel lblClient = createLabel("Client");
        lblClient.setBounds(45, 120, 140, 24);

        clientComboBox = createComboBox(new String[]{});
        clientComboBox.setBounds(45, 148, 525, 42);

        JLabel lblDate = createLabel("Follow-Up Date");
        lblDate.setBounds(45, 205, 160, 24);

        followUpDateTxt = createTextField();
        followUpDateTxt.setBounds(45, 233, 245, 42);
        followUpDateTxt.setToolTipText("Example: 2026-05-05");

        JLabel lblType = createLabel("Follow-Up Type");
        lblType.setBounds(325, 205, 160, 24);

        followUpTypeComboBox = createComboBox(new String[]{
                "Call", "Meeting", "Email", "WhatsApp", "Other"
        });
        followUpTypeComboBox.setBounds(325, 233, 245, 42);

        JLabel lblDetails = createLabel("Details");
        lblDetails.setBounds(45, 290, 140, 24);

        detailsTxt = new JTextArea();
        detailsTxt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        detailsTxt.setForeground(TEXT_COLOR);
        detailsTxt.setLineWrap(true);
        detailsTxt.setWrapStyleWord(true);
        detailsTxt.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));

        JScrollPane detailsScroll = new JScrollPane(detailsTxt);
        detailsScroll.setBounds(45, 318, 525, 115);
        detailsScroll.setBorder(null);

        JLabel lblNextAction = createLabel("Next Action");
        lblNextAction.setBounds(45, 448, 140, 24);

        nextActionTxt = createTextField();
        nextActionTxt.setBounds(45, 476, 525, 42);

        addBtn = createActionButton("Add Follow-Up", "/com/smartcrm/images/add-followup.png", ACCENT_COLOR, Color.WHITE);
        addBtn.setBounds(140, 535, 165, 45);

        resetBtn = createActionButton("Clear", "/com/smartcrm/images/clear.png", Color.WHITE, TEXT_COLOR);
        resetBtn.setBounds(325, 535, 150, 45);
        resetBtn.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        cardPanel.add(lblTitle);
        cardPanel.add(lblSubtitle);

        cardPanel.add(lblClient);
        cardPanel.add(clientComboBox);

        cardPanel.add(lblDate);
        cardPanel.add(followUpDateTxt);

        cardPanel.add(lblType);
        cardPanel.add(followUpTypeComboBox);

        cardPanel.add(lblDetails);
        cardPanel.add(detailsScroll);

        cardPanel.add(lblNextAction);
        cardPanel.add(nextActionTxt);

        cardPanel.add(addBtn);
        cardPanel.add(resetBtn);

        mainPanel.add(cardPanel);

        addBtn.addActionListener(e -> addFollowUpAction());
        resetBtn.addActionListener(e -> resetValue());

        getRootPane().setDefaultButton(addBtn);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setForeground(TEXT_COLOR);
        textField.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(0, 12, 0, 12)
        ));
        return textField;
    }

    private JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBox.setBackground(Color.WHITE);
        comboBox.setForeground(TEXT_COLOR);
        comboBox.setBorder(new LineBorder(BORDER_COLOR, 1, true));
        return comboBox;
    }

    private JButton createActionButton(String text, String iconPath, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(10);
        button.setBorderPainted(false);
        button.setMargin(new Insets(0, 18, 0, 0));

        if (iconPath != null) {
            button.setIcon(loadIcon(iconPath, 16, 16));
        }

        return button;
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

    private void fillClientComboBox() {
        clientComboBox.removeAllItems();

        try {
            ClientDao clientDao = new ClientDao();
            ResultSet rs = clientDao.getAllClients();

            while (rs.next()) {
                String item = rs.getInt("id") + " - " + rs.getString("clientName");
                clientComboBox.addItem(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading clients.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void resetValue() {
        if (clientComboBox.getItemCount() > 0) {
            clientComboBox.setSelectedIndex(0);
        }
        followUpDateTxt.setText("");
        followUpTypeComboBox.setSelectedIndex(0);
        detailsTxt.setText("");
        nextActionTxt.setText("");
        followUpDateTxt.requestFocus();
    }

    private void addFollowUpAction() {
        if (clientComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "No client found. Please add a client first!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String clientItem = clientComboBox.getSelectedItem().toString();
        int clientId = Integer.parseInt(clientItem.split(" - ")[0]);

        String followUpDate = followUpDateTxt.getText().trim();
        String followUpType = followUpTypeComboBox.getSelectedItem().toString();
        String details = detailsTxt.getText().trim();
        String nextAction = nextActionTxt.getText().trim();

        if (followUpDate.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Follow-up date is required!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            followUpDateTxt.requestFocus();
            return;
        }

        FollowUp followUp = new FollowUp(clientId, followUpDate, followUpType, details, nextAction);
        FollowUpDao followUpDao = new FollowUpDao();

        int result = followUpDao.addFollowUp(followUp);

        if (result == 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Follow-up added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            resetValue();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add follow-up!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddFollowUpFrm().setVisible(true));
    }
}