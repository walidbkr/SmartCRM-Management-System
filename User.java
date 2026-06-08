package com.smartcrm;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentDao {

    public boolean addPayment(Payment payment) {

        boolean success = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO payments "
                    + "(client_id, amount, payment_date, method, status, notes) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, payment.getClientId());
            pst.setDouble(2, payment.getAmount());
            pst.setString(3, payment.getPaymentDate());
            pst.setString(4, payment.getMethod());
            pst.setString(5, payment.getStatus());
            pst.setString(6, payment.getNotes());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                success = true;
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }
}