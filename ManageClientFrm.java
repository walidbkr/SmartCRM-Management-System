package com.smartcrm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FollowUpDao {

    public int addFollowUp(FollowUp followUp) {
        String sql = "INSERT INTO t_followup(clientId, followUpDate, followUpType, details, nextAction) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setInt(1, followUp.getClientId());
            pst.setString(2, followUp.getFollowUpDate());
            pst.setString(3, followUp.getFollowUpType());
            pst.setString(4, followUp.getDetails());
            pst.setString(5, followUp.getNextAction());

            int result = pst.executeUpdate();

            pst.close();
            conn.close();

            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public ResultSet getAllFollowUps() {
        ResultSet rs = null;
        String sql = "SELECT f.id, f.clientId, c.clientName, f.followUpDate, f.followUpType, f.details, f.nextAction " +
                     "FROM t_followup f INNER JOIN t_client c ON f.clientId = c.id ORDER BY f.id DESC";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    public int deleteFollowUp(int id) {
        String sql = "DELETE FROM t_followup WHERE id=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);

            int result = pst.executeUpdate();

            pst.close();
            conn.close();

            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}