package dao;

import dao.database.BaseAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modele.Cheque;

public class ChequeDAO {

    // 🔍 Récupérer un chèque par son ID
    public static Cheque findById(int idCheque) throws SQLException {
        Cheque cheque = null;

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM cheque WHERE id_cheque = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, idCheque);

            rs = st.executeQuery();

            if (rs.next()) {
                cheque = new Cheque(
                    rs.getInt("id_cheque"),
                    rs.getInt("id_compte"),
                    rs.getDate("dateValide")
                );
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return cheque;
    }

    public static void insert(Cheque cheque) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "INSERT INTO cheque(id_cheque,id_compte, dateValide) VALUES (?, ?, ?)";
            st = conn.prepareStatement(sql);

            st.setInt(1, cheque.getIdCheque());
            st.setInt(2, cheque.getIdCompte());
            st.setDate(3, cheque.getDateValide());
            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void update(Cheque cheque) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "UPDATE cheque SET id_compte = ?, dateValide = ? WHERE id_cheque = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, cheque.getIdCompte());
            st.setDate(2, (cheque.getDateValide()));
            st.setInt(3, cheque.getIdCheque());

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void delete(int idCheque) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM cheque WHERE id_cheque = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, idCheque);

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static List<Cheque> findAll() throws SQLException {
        List<Cheque> cheques = new ArrayList<>();

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM cheque";
            st = conn.prepareStatement(sql);

            rs = st.executeQuery();

            while (rs.next()) {
                Cheque cheque = new Cheque(
                    rs.getInt("id_cheque"),
                    rs.getInt("id_compte"),
                    rs.getDate("dateValide")
                );
                cheques.add(cheque);
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return cheques;
    }
}
