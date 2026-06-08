package com.smartcrm;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class ManageClientFrm extends JFrame {

    private JTextField txtSearch;

    private JTextField txtId;
    private JTextField txtClientName;
    private JTextField txtCompany;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtAddress;

    private JComboBox<String> cbStatus;
    private JComboBox<String> cbSource;

    private JTextArea txtNotes;

    private JButton btnSearch;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable table;
    private DefaultTableModel tableModel;

    private final Color BG_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color PRIMARY_COLOR = Color.decode("#1E3A5F");
    private final Color ACCENT_COLOR = Color.decode("#2F6FED");
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");
    private final Color TEXT_COLOR = Color.decode("#1F2937");
    private final Color SUBTEXT_COLOR = Color.decode("#6B7280");
    private final Color DELETE_COLOR = Color.decode("#E05A5A");

    public ManageClientFrm() {
        initUI();
        fillTable("");
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Manage Clients");
        setSize(1280, 820);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        setContentPane(mainPanel);

        JPanel topCard = buildTopSection();
        JPanel tableCard = buildTableSection();
        JPanel formCard = buildFormSection();

        mainPanel.add(topCard, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 18));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.add(tableCard, BorderLayout.CENTER);
        centerPanel.add(formCard, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> searchClients());
        btnClear.addActionListener(e -> clearForm());
        btnUpdate.addActionListener(e -> updateClient());
        btnDelete.addActionListener(e -> deleteClient());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                setFormFromSelectedRow();
            }
        });

        getRootPane().setDefaultButton(btnSearch);
    }

    private JPanel buildTopSection() {
        JPanel topCard = createCardPanel();
        topCard.setLayout(new BorderLayout());

        JPanel leftBox = new JPanel();
        leftBox.setBackground(CARD_COLOR);
        leftBox.setLayout(new BoxLayout(leftBox, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("Manage Clients");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(PRIMARY_COLOR);

        JLabel lblSub = new JLabel("Search, update, and delete client records");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(SUBTEXT_COLOR);

        leftBox.add(lblTitle);
        leftBox.add(Box.createVerticalStrut(6));
        leftBox.add(lblSub);

        JPanel rightBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBox.setBackground(CARD_COLOR);

        txtSearch = createTextField();
        txtSearch.setPreferredSize(new Dimension(260, 42));

        btnSearch = createActionButton("Search", "/com/smartcrm/images/search.png", ACCENT_COLOR, Color.WHITE);
        btnSearch.setPreferredSize(new Dimension(140, 42));

        rightBox.add(txtSearch);
        rightBox.add(btnSearch);

        topCard.add(leftBox, BorderLayout.WEST);
        topCard.add(rightBox, BorderLayout.EAST);

        return topCard;
    }

    private JPanel buildTableSection() {
        JPanel tableCard = createCardPanel();
        tableCard.setLayout(new BorderLayout(0, 15));

        JLabel lblTableTitle = new JLabel("Clients List");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTableTitle.setForeground(TEXT_COLOR);

        String[] columns = {
                "ID", "Client Name", "Company", "Phone", "Email",
                "Address", "Status", "Source", "Notes"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setSelectionBackground(Color.decode("#DCE8FF"));
        table.setSelectionForeground(TEXT_COLOR);
        table.setGridColor(Color.decode("#E5EAF0"));
        table.setShowGrid(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(Color.decode("#EEF3F8"));
        header.setForeground(TEXT_COLOR);
        header.setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        tableCard.add(lblTableTitle, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        return tableCard;
    }

    private JPanel buildFormSection() {
        JPanel formCard = createCardPanel();
        formCard.setLayout(null);
        formCard.setPreferredSize(new Dimension(1200, 280));

        JLabel lblSectionTitle = new JLabel("Edit Client Details");
        lblSectionTitle.setBounds(20, 10, 220, 28);
        lblSectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblSectionTitle.setForeground(TEXT_COLOR);

        // Row 1
        JLabel lblId = createLabel("ID");
        lblId.setBounds(20, 50, 120, 24);

        txtId = createTextField();
        txtId.setBounds(20, 78, 170, 40);
        txtId.setEditable(false);
        txtId.setBackground(Color.decode("#F8FAFC"));

        JLabel lblClientName = createLabel("Client Name");
        lblClientName.setBounds(215, 50, 140, 24);

        txtClientName = createTextField();
        txtClientName.setBounds(215, 78, 220, 40);

        JLabel lblCompany = createLabel("Company");
        lblCompany.setBounds(460, 50, 120, 24);

        txtCompany = createTextField();
        txtCompany.setBounds(460, 78, 220, 40);

        JLabel lblPhone = createLabel("Phone");
        lblPhone.setBounds(705, 50, 120, 24);

        txtPhone = createTextField();
        txtPhone.setBounds(705, 78, 220, 40);

        JLabel lblEmail = createLabel("Email");
        lblEmail.setBounds(950, 50, 120, 24);

        txtEmail = createTextField();
        txtEmail.setBounds(950, 78, 220, 40);

        // Row 2
        JLabel lblAddress = createLabel("Address");
        lblAddress.setBounds(20, 130, 120, 24);

        txtAddress = createTextField();
        txtAddress.setBounds(20, 158, 415, 40);

        JLabel lblStatus = createLabel("Status");
        lblStatus.setBounds(460, 130, 120, 24);

        cbStatus = createComboBox(new String[]{"New", "Interested", "Customer"});
        cbStatus.setBounds(460, 158, 220, 40);

        JLabel lblSource = createLabel("Source");
        lblSource.setBounds(705, 130, 120, 24);

        cbSource = createComboBox(new String[]{"Facebook", "Instagram", "WhatsApp", "Website", "Phone Call", "Referral"});
        cbSource.setBounds(705, 158, 220, 40);

        JLabel lblNotes = createLabel("Notes");
        lblNotes.setBounds(950, 130, 120, 24);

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
        notesScroll.setBounds(950, 158, 220, 72);
        notesScroll.setBorder(null);

        btnUpdate = createActionButton("Update", "/com/smartcrm/images/edit.png", ACCENT_COLOR, Color.WHITE);
        btnUpdate.setBounds(320, 225, 160, 42);

        btnDelete = createActionButton("Delete", "/com/smartcrm/images/delete.png", DELETE_COLOR, Color.WHITE);
        btnDelete.setBounds(500, 225, 160, 42);

        btnClear = createActionButton("Clear", "/com/smartcrm/images/clear.png", Color.WHITE, TEXT_COLOR);
        btnClear.setBounds(680, 225, 160, 42);
        btnClear.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        formCard.add(lblSectionTitle);

        formCard.add(lblId);
        formCard.add(txtId);

        formCard.add(lblClientName);
        formCard.add(txtClientName);

        formCard.add(lblCompany);
        formCard.add(txtCompany);

        formCard.add(lblPhone);
        formCard.add(txtPhone);

        formCard.add(lblEmail);
        formCard.add(txtEmail);

        formCard.add(lblAddress);
        formCard.add(txtAddress);

        formCard.add(lblStatus);
        formCard.add(cbStatus);

        formCard.add(lblSource);
        formCard.add(cbSource);

        formCard.add(lblNotes);
        formCard.add(notesScroll);

        formCard.add(btnUpdate);
        formCard.add(btnDelete);
        formCard.add(btnClear);

        return formCard;
    }

    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));
        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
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

    private void fillTable(String clientName) {
        tableModel.setRowCount(0);
        ClientDao clientDao = new ClientDao();
        ResultSet rs = null;

        try {
            if (clientName == null || clientName.trim().equals("")) {
                rs = clientDao.getAllClients();
            } else {
                rs = clientDao.searchClients(clientName);
            }

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("clientName"),
                        rs.getString("company"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("status"),
                        rs.getString("source"),
                        rs.getString("notes")
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading client data.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void searchClients() {
        fillTable(txtSearch.getText().trim());
    }

    private void setFormFromSelectedRow() {
        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        txtId.setText(tableModel.getValueAt(row, 0).toString());
        txtClientName.setText(tableModel.getValueAt(row, 1).toString());
        txtCompany.setText(tableModel.getValueAt(row, 2).toString());
        txtPhone.setText(tableModel.getValueAt(row, 3).toString());
        txtEmail.setText(tableModel.getValueAt(row, 4).toString());
        txtAddress.setText(tableModel.getValueAt(row, 5).toString());
        cbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());
        cbSource.setSelectedItem(tableModel.getValueAt(row, 7).toString());
        txtNotes.setText(tableModel.getValueAt(row, 8).toString());
    }

    private void updateClient() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a client from the table first.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (txtClientName.getText().trim().isEmpty()) {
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
        client.setId(Integer.parseInt(txtId.getText().trim()));
        client.setClientName(txtClientName.getText().trim());
        client.setCompany(txtCompany.getText().trim());
        client.setPhone(txtPhone.getText().trim());
        client.setEmail(txtEmail.getText().trim());
        client.setAddress(txtAddress.getText().trim());
        client.setStatus(cbStatus.getSelectedItem().toString());
        client.setSource(cbSource.getSelectedItem().toString());
        client.setNotes(txtNotes.getText().trim());

        ClientDao clientDao = new ClientDao();
        int result = clientDao.updateClient(client);

        if (result == 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Client updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            fillTable(txtSearch.getText().trim());
            clearForm();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update client.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteClient() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a client from the table first.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Do you want to delete this client?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(txtId.getText().trim());
        ClientDao clientDao = new ClientDao();
        int result = clientDao.deleteClient(id);

        if (result == 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Client deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            fillTable(txtSearch.getText().trim());
            clearForm();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete client.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtClientName.setText("");
        txtCompany.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        cbStatus.setSelectedIndex(0);
        cbSource.setSelectedIndex(0);
        txtNotes.setText("");
        table.clearSelection();
        txtClientName.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageClientFrm().setVisible(true));
    }
}