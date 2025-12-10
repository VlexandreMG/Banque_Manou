package dao;

import dao.database.BaseAccess;
import java.sql.*;
import java.util.*;
import modele.*;

public class StatusDAO {

    public static List<Status> findall() throws SQLException {
        List<Status> listeStatus = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String querry = "SELECT * FROM status";

        try {
            con = BaseAccess.connect();
            ps = con.prepareStatement(querry);
            rs = ps.executeQuery();

            while (rs.next()) { 
                // Status st = new Status();
                // st.setId(rs.getInt("id"));
                // st.setLibelle(rs.getString("libelle"));

                Status st = new Status(
                    rs.getInt("id"),
                    rs.getString("libelle")
                );

                listeStatus.add(st);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (rs != null) {
                rs.close();
            }

            if (ps != null) {
                ps.close();
            }

            if (con != null) {
                con.close();
            }
        }
        return listeStatus;
    }
}