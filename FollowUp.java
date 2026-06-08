package com.smartcrm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClientDao {

    public int addClient(Client client) {
        String sql = "INSERT INTO t_client(clientName, company, phone, email, address, status, source, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, client.getClientName());
            pst.setString(2, client.getCompany());
            pst.setString(3, client.getPhone());
            pst.setString(4, client.getEmail());
            pst.setString(5, client.getAddress());
            pst.setString(6, client.getStatus());
            pst.setString(7, client.getSource());
            pst.setString(8, client.getNotes());

            return pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public ResultSet getAllClients() {
        String sql = "SELECT * FROM t_client";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            return pst.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public ResultSet searchClients(String clientName) {
        String sql = "SELECT * FROM t_client WHERE clientName LIKE ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + clientName + "%");
            return pst.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public ResultSet searchClientByName(String clientName) {
        return searchClients(clientName);
    }

    public int updateClient(Client client) {
        String sql = "UPDATE t_client SET clientName=?, company=?, phone=?, email=?, address=?, status=?, source=?, notes=? WHERE id=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, client.getClientName());
            pst.setString(2, client.getCompany());
            pst.setString(3, client.getPhone());
            pst.setString(4, client.getEmail());
            pst.setString(5, client.getAddress());
            pst.setString(6, client.getStatus());
            pst.setString(7, client.getSource());
            pst.setString(8, client.getNotes());
            pst.setInt(9, client.getId());

            return pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int deleteClient(int id) {
        String sql = "DELETE FROM t_client WHERE id=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);

            return pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getTotalClientsCount() {
        String sql = "SELECT COUNT(*) FROM t_client";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getClientsCountByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM t_client WHERE status=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, status);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ===== Methods القديمة باش يبقى الكود القديم خدام =====

    public int getClientCount() {
        return getTotalClientsCount();
    }

    public int getInterestedClientCount() {
        return getClientsCountByStatus("Interested");
    }

    public int getCustomerCount() {
        return getClientsCountByStatus("Customer");
    }
}