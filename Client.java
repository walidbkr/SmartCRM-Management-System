package com.smartcrm;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class AddClientFrm extends JFrame {

    private JTextField txtClientName;
    private JTextField txtCompany;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtAddress;
    private JComboBox<String> cbStatus;
    private JComboBox<String> cbSource;
    private JTextArea txtNotes;
    private JButton btnAdd;
    private JButton btnReset;

    private final Color BG_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color PRIMARY_COLOR = Color.decode("#1E3A5F");
    private final Color ACCENT_COLOR = Color.decode("#2F6FED");
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");
    private final Color TEXT_COLOR = Color.decode("#1F2937");
    private final Color SUBTEXT_COLOR = Color.decode("#6B7280");

    public AddClientFrm() {
        initUI();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Add Client");
        setSize(760, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG_COLOR);
        setContentPane(mainPanel);

        JPanel cardPanel = new JPanel(null);
        cardPanel.setPreferredSize(new Dimension(620, 620));
        cardPanel.setBackground(CARD_COLOR);
        cardPanel.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(0, 0, 0, 0)
        ));

        JLabel lblTitle = new JLabel("Add New Client", SwingConstants.CENTER);
        lblTitle.setBounds(150, 25, 320, 40);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(PRIMARY_COLOR);

        JLabel lblSubtitle = new JLabel("Create a new client record", SwingConstants.CENTER);
        lblSubtitle.setBounds(165, 65, 290, 22);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(SUBTEXT_COLOR);

        // Row 1
        JLabel lblClientName = createLabel("Client Name");
        lblClientName.setBounds(45, 110, 140, 24);

        txtClientName = createTextField();
        txtClientName.setBounds(45, 138, 245, 42);

        JLabel lblCompany = createLabel("Company");
        lblCompany.setBounds(325, 110, 140, 24);

        txtCompany = createTextField();
        txtCompany.setBounds(325, 138, 245, 42);

        // Row 2
        JLabel lblPhone = createLabel("Phone");
        lblPhone.setBounds(45, 195, 140, 24);

        txtPhone = createTextField();
        txtPhone.setBounds(45, 223, 245, 42);

        JLabel lblEmail = createLabel("Email");
        lblEmail.setBounds(325, 195, 140, 24);

        txtEmail = createTextField();
        txtEmail.setBounds(325, 223, 245, 42);

        // Row 3
        JLabel lblAddress = createLabel("Address");
        lblAddress.setBounds(45, 280, 140, 24);

        txtAddress = createTextField();
        txtAddress.setBounds(45, 308, 525, 42);

        // Row 4
        JLabel lblStatus = createLabel("Status");
        lblStatus.setBounds(45, 365, 140, 24);

        cbStatus = createComboBox(new String[]{"New", "Interested", "Customer"});
        cbStatus.setBounds(45, 393, 245, 42);

        JLabel lblSource = createLabel("Source");
        lblSource.setBounds(325, 365, 140, 24);

        cbSource = createComboBox(new String[]{"Facebook", "Instagram", "WhatsApp", "Website", "Phone Call", "Referral"});
        cbSource.setBounds(325, 393, 245, 42);

        // Notes
        JLabel lblNotes = createLabel("Notes");
        lblNotes.setBounds(45, 450, 140, 24);

        txtNotes = new JTextArea();
        txtNotes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNotes.setForeground(TEXT_COLOR);
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        txtNotes.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));

        JScrollPane notesScroll = new JScrollPane(txtNotes);
        notesScroll.setBounds(45, 478, 525, 80);
        notesScroll.setBorder(null);

        btnAdd = createActionButton("Add Client", "/com/smartcrm/images/add-client.png", ACCENT_COLOR, Color.WHITE);
        btnAdd.setBounds(140, 575, 150, 45);

        btnReset = createActionButton("Clear", "/com/smartcrm/images/clear.png", Color.WHITE, TEXT_COLOR);
        btnReset.setBounds(320, 575, 150, 45);
        btnReset.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        cardPanel.add(lblTitle);
        cardPanel.add(lblSubtitle);

        cardPanel.add(lblClientName);
        cardPanel.add(txtClientName);
        cardPanel.add(lblCompany);
        cardPanel.add(txtCompany);

        cardPanel.add(lblPhone);
        cardPanel.add(txtPhone);
        cardPanel.add(lblEmail);
        cardPanel.add(txtEmail);

        cardPanel.add(lblAddress);
        cardPanel.add(txtAddress);

        cardPanel.add(lblStatus);
        cardPanel.add(cbStatus);
        cardPanel.add(lblSource);
        cardPanel.add(cbSource);

        cardPanel.add(lblNotes);
        cardPanel.add(notesScroll);

        cardPanel.add(btnAdd);
        cardPanel.add(btnReset);

        mainPanel.add(cardPanel);

        btnAdd.addActionListener(e -> addClient());
        btnReset.addActionListener(e -> resetForm());

        getRootPane().setDefaultButton(btnAdd);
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

    private void addClient() {
        String clientName = txtClientName.getText().trim();
        String company = txtCompany.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String address = txtAddress.getText().trim();
        String status = cbStatus.getSelectedItem().toString();
        String source = cbSource.getSelectedItem().toString();
        String notes = txtNotes.getText().trim();

        if (clientName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Client name is required.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            txtClientName.requestFocus();
            return;
        }

        Client client = new Client();
        client.setClientName(clientName);
        client.setCompany(company);
        client.setPhone(phone);
        client.setEmail(email);
        client.setAddress(address);
        client.setStatus(status);
        client.setSource(source);
        client.setNotes(notes);

        ClientDao clientDao = new ClientDao();
        int result = clientDao.addClient(client);

        if (result == 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Client added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            resetForm();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add client.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void resetForm() {
        txtClientName.setText("");
        txtCompany.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        cbStatus.setSelectedIndex(0);
        cbSource.setSelectedIndex(0);
        txtNotes.setText("");
        txtClientName.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddClientFrm().setVisible(true));
    }
}