package dao;

import dao.database.BaseAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modele.Compte;
import java.util.ArrayList;
import java.util.List;

public class CompteDAO {

    public static Compte findById(int idCompte) throws SQLException {
        Compte compte = null;

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM compte WHERE id_compte = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, idCompte);

            rs = st.executeQuery();

            if (rs.next()) {
                compte = new Compte(
                    rs.getInt("id_compte"),
                    rs.getString("nom_compte"),
                    rs.getDouble("solde"),
                    rs.getInt("id_proprio")
                );
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return compte;
    }

    public static void insert(Compte compte) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "INSERT INTO compte(nom_compte, solde, id_proprio) VALUES (?, ?, ?)";
            st = conn.prepareStatement(sql);

            st.setString(1, compte.getNomCompte());
            st.setDouble(2, compte.getSolde());
            st.setInt(3, compte.getIdProprio());

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void update(Compte compte) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "UPDATE compte SET nom_compte = ?, solde = ?, id_proprio = ? WHERE id_compte = ?";
            st = conn.prepareStatement(sql);

            st.setString(1, compte.getNomCompte());
            st.setDouble(2, compte.getSolde());
            st.setInt(3, compte.getIdProprio());
            st.setInt(4, compte.getIdCompte());

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void delete(int idCompte) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM compte WHERE id_compte = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, idCompte);

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static List<Compte> findAll() throws SQLException {
        List<Compte> comptes = new ArrayList<>();

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM compte";
            st = conn.prepareStatement(sql);

            rs = st.executeQuery();

            while (rs.next()) {
                Compte compte = new Compte(
                    rs.getInt("id_compte"),
                    rs.getString("nom_compte"),
                    rs.getDouble("solde"),
                    rs.getInt("id_proprio")
                );
                comptes.add(compte);
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return comptes;
    }

}
