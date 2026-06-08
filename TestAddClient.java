package com.smartcrm;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class ManageFollowUpFrm extends JFrame {

    private JTable followUpTable;
    private DefaultTableModel tableModel;
    private JButton deleteBtn;
    private JButton refreshBtn;

    private final Color BG_COLOR = Color.decode("#F4F6F9");
    private final Color CARD_COLOR = Color.WHITE;
    private final Color PRIMARY_COLOR = Color.decode("#1E3A5F");
    private final Color ACCENT_COLOR = Color.decode("#2F6FED");
    private final Color DELETE_COLOR = Color.decode("#E05A5A");
    private final Color BORDER_COLOR = Color.decode("#D9E2EC");
    private final Color TEXT_COLOR = Color.decode("#1F2937");
    private final Color SUBTEXT_COLOR = Color.decode("#6B7280");

    public ManageFollowUpFrm() {
        initUI();
        fillTable();
    }

    private void initUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Manage Follow-Ups");
        setSize(1120, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(18, 18, 18, 18));
        setContentPane(mainPanel);

        JPanel topCard = buildTopSection();
        JPanel tableCard = buildTableSection();
        JPanel bottomCard = buildBottomSection();

        mainPanel.add(topCard, BorderLayout.NORTH);
        mainPanel.add(tableCard, BorderLayout.CENTER);
        mainPanel.add(bottomCard, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> fillTable());
        deleteBtn.addActionListener(e -> deleteFollowUpAction());
    }

    private JPanel buildTopSection() {
        JPanel topCard = createCardPanel();
        topCard.setLayout(new BoxLayout(topCard, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("Manage Follow-Ups");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(PRIMARY_COLOR);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("View and delete follow-up records");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(SUBTEXT_COLOR);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        topCard.add(lblTitle);
        topCard.add(Box.createVerticalStrut(6));
        topCard.add(lblSub);

        return topCard;
    }

    private JPanel buildTableSection() {
        JPanel tableCard = createCardPanel();
        tableCard.setLayout(new BorderLayout(0, 15));

        JLabel lblTableTitle = new JLabel("Follow-Up List");
        lblTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTableTitle.setForeground(TEXT_COLOR);

        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{
                "ID", "Client ID", "Client Name", "Date", "Type", "Details", "Next Action"
        });

        followUpTable = new JTable(tableModel) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        followUpTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        followUpTable.setRowHeight(28);
        followUpTable.setSelectionBackground(Color.decode("#DCE8FF"));
        followUpTable.setSelectionForeground(TEXT_COLOR);
        followUpTable.setGridColor(Color.decode("#E5EAF0"));
        followUpTable.setShowGrid(true);
        followUpTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = followUpTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(Color.decode("#EEF3F8"));
        header.setForeground(TEXT_COLOR);
        header.setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(followUpTable);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        tableCard.add(lblTableTitle, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        return tableCard;
    }

    private JPanel buildBottomSection() {
        JPanel bottomCard = createCardPanel();
        bottomCard.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5));

        refreshBtn = createActionButton("Refresh", "/com/smartcrm/images/search.png", ACCENT_COLOR, Color.WHITE);
        refreshBtn.setPreferredSize(new Dimension(150, 42));

        deleteBtn = createActionButton("Delete Follow-Up", "/com/smartcrm/images/delete.png", DELETE_COLOR, Color.WHITE);
        deleteBtn.setPreferredSize(new Dimension(190, 42));

        bottomCard.add(refreshBtn);
        bottomCard.add(deleteBtn);

        return bottomCard;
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

    private void fillTable() {
        tableModel.setRowCount(0);
        FollowUpDao followUpDao = new FollowUpDao();

        try {
            ResultSet rs = followUpDao.getAllFollowUps();

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getInt("clientId"),
                        rs.getString("clientName"),
                        rs.getString("followUpDate"),
                        rs.getString("followUpType"),
                        rs.getString("details"),
                        rs.getString("nextAction")
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading follow-up data.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteFollowUpAction() {
        int row = followUpTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a follow-up to delete!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this follow-up?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        FollowUpDao followUpDao = new FollowUpDao();
        int result = followUpDao.deleteFollowUp(id);

        if (result == 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Follow-up deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            fillTable();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete follow-up!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageFollowUpFrm().setVisible(true));
    }
}