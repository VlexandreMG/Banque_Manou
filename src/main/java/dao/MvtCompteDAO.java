package dao;

import dao.database.BaseAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modele.MvtCompte;

public class MvtCompteDAO {

    public static List<MvtCompte> findById(int idCompte) throws SQLException {
        List<MvtCompte> mvt = new ArrayList<>();
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM mvtCompte WHERE id_compte = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, idCompte);
            rs = st.executeQuery();

            while (rs.next()) {
                mvt.add(new MvtCompte(
                    rs.getInt("id_mvt"),
                    rs.getDate("date_mvt"),
                    rs.getInt("id_compte"),
                    rs.getString("type"),
                    rs.getDouble("montant"),
                    rs.getString("moyen")
                ));
            }
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return mvt;
    }

    public static double solde(int idCompte) throws SQLException {
        List<MvtCompte> ls = findById(idCompte);
        double solde = 0;

        for (MvtCompte m : ls) {
            if(m.getType().equals("D")){ 
                solde -= m.getMontant();
            }else {
                solde += m.getMontant();
            }
            System.out.println(m.getMontant());
        }

        return solde;
    }

    public static void insert(MvtCompte mvt) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "INSERT INTO mvtCompte(date_mvt, id_compte, type, montant, moyen) VALUES ( NOW() , ?, ?, ?, ?)";
            st = conn.prepareStatement(sql);

            st.setInt(1, mvt.getIdCompte());
            st.setString(2, mvt.getType());
            st.setDouble(3, mvt.getMontant());
            st.setString(4, mvt.getMoyen());

            st.executeUpdate();
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }


    public static void insert(MvtCompte mvt , Connection conn) throws SQLException {
        PreparedStatement st = null;

        try {
            String sql = "INSERT INTO mvtCompte(date_mvt, id_compte, type, montant, moyen) VALUES ( NOW() , ?, ?, ?, ?)";
            st = conn.prepareStatement(sql);

            st.setInt(1, mvt.getIdCompte());
            st.setString(2, mvt.getType());
            st.setDouble(3, mvt.getMontant());
            st.setString(4, mvt.getMoyen());

            st.executeUpdate();
        } catch(SQLException e){
            conn.rollback();
            if ( conn != null ) conn.close(); 
            throw e;
        } finally {
            if (st != null) st.close();
        }
    }


    public static void update(MvtCompte mvt) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "UPDATE mvtCompte SET date_mvt = ?, id_compte = ?, type = ?, montant = ?, moyen = ? WHERE idMvt = ?";
            st = conn.prepareStatement(sql);

            st.setDate(1, new java.sql.Date(mvt.getDateMvt().getTime()));
            st.setInt(2, mvt.getIdCompte());
            st.setString(3, mvt.getType());
            st.setDouble(4, mvt.getMontant());
            st.setString(5, mvt.getMoyen());
            st.setInt(6, mvt.getIdMvt());

            st.executeUpdate();
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    // ❌ Supprimer un mouvement
    public static void delete(int idMvt) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM mvtCompte WHERE idMvt = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, idMvt);
            st.executeUpdate();
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    // 📜 Récupérer tous les mouvements
    public static List<MvtCompte> findAll() throws SQLException {
        List<MvtCompte> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM mvtCompte";
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();

            while (rs.next()) {
                MvtCompte mvt = new MvtCompte(
                    rs.getInt("idMvt"),
                    rs.getDate("date_mvt"),
                    rs.getInt("idCompte"),
                    rs.getString("type"),
                    rs.getDouble("montant"),
                    rs.getString("moyen")
                );
                list.add(mvt);
            }
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return list;
    }
}
