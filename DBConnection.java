package com.smartcrm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddPaymentFrm extends JFrame {

    private JTextField clientIdField;
    private JTextField amountField;
    private JTextField dateField;
    private JTextField methodField;
    private JTextField statusField;
    private JTextArea notesArea;

    public AddPaymentFrm() {

        setTitle("Add Payment");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Add New Payment");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(100, 20, 200, 30);
        panel.add(title);

        JLabel clientLabel = new JLabel("Client ID:");
        clientLabel.setBounds(30, 80, 100, 25);
        panel.add(clientLabel);

        clientIdField = new JTextField();
        clientIdField.setBounds(150, 80, 180, 25);
        panel.add(clientIdField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 120, 100, 25);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(150, 120, 180, 25);
        panel.add(amountField);

        JLabel dateLabel = new JLabel("Payment Date:");
        dateLabel.setBounds(30, 160, 100, 25);
        panel.add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(150, 160, 180, 25);
        panel.add(dateField);

        JLabel methodLabel = new JLabel("Method:");
        methodLabel.setBounds(30, 200, 100, 25);
        panel.add(methodLabel);

        methodField = new JTextField();
        methodField.setBounds(150, 200, 180, 25);
        panel.add(methodField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(30, 240, 100, 25);
        panel.add(statusLabel);

        statusField = new JTextField();
        statusField.setBounds(150, 240, 180, 25);
        panel.add(statusField);

        JLabel notesLabel = new JLabel("Notes:");
        notesLabel.setBounds(30, 280, 100, 25);
        panel.add(notesLabel);

        notesArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(notesArea);
        scrollPane.setBounds(150, 280, 180, 80);
        panel.add(scrollPane);

        JButton saveBtn = new JButton("Save Payment");
        saveBtn.setBounds(110, 390, 160, 40);
        panel.add(saveBtn);

        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int clientId = Integer.parseInt(clientIdField.getText());
                double amount = Double.parseDouble(amountField.getText());

                String paymentDate = dateField.getText();
                String method = methodField.getText();
                String status = statusField.getText();
                String notes = notesArea.getText();

                Payment payment = new Payment(
                        clientId,
                        amount,
                        paymentDate,
                        method,
                        status,
                        notes
                );

                PaymentDao dao = new PaymentDao();

                boolean saved = dao.addPayment(payment);

                if (saved) {
                    JOptionPane.showMessageDialog(null,
                            "Payment Added Successfully!");
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Failed to Add Payment!");
                }
            }
        });

        add(panel);
        setVisible(true);
    }
}