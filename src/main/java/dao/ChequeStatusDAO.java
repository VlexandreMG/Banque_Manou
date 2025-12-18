package dao;

import dao.database.BaseAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modele.ChequeStatus;

public class ChequeStatusDAO {

    public static ChequeStatus findById(int id) throws SQLException {
        ChequeStatus cs = null;

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM chequeStatus WHERE id = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, id);

            rs = st.executeQuery();

            if (rs.next()) {
                cs = new ChequeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_cheque"),
                    rs.getInt("id_status"),
                    rs.getDate("date_change"),
                    rs.getString("porteur")
                );
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return cs;
    }

    public static ChequeStatus actualStatus(int idCheque) throws  SQLException {
        ChequeStatus cs = null;

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM chequeStatus WHERE id_cheque = ? ORDER BY date_change DESC";
            st = conn.prepareStatement(sql);
            st.setInt(1, idCheque);

            rs = st.executeQuery();

            if (rs.next()) {
                cs = new ChequeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_cheque"),
                    rs.getInt("id_status"),
                    rs.getDate("date_change"),
                    rs.getString("porteur")
                );
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return cs;
    }

    public static void insert(ChequeStatus cs) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "INSERT INTO chequeStatus(id_cheque, id_status, date_change, porteur) VALUES (?, ?, NOW(), ?)";
            st = conn.prepareStatement(sql);

            st.setInt(1, cs.getIdCheque());
            st.setInt(2, cs.getIdStatus());
            st.setString(3, cs.getPorteur());

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void insert(ChequeStatus cs , Connection conn) throws SQLException {
        PreparedStatement st = null;

        try {
            String sql = "INSERT INTO chequeStatus(id_cheque, id_status, date_change, porteur) VALUES (?, ?, NOW(), ?)";
            st = conn.prepareStatement(sql);

            st.setInt(1, cs.getIdCheque());
            st.setInt(2, cs.getIdStatus());
            st.setString(3, cs.getPorteur());

            st.executeUpdate();

        } catch (SQLException e) {
            conn.rollback();

            if (conn != null) conn.close();
            
            throw e;
        } finally {
            if (st != null) {
                st.close();
            }
        }
    }

    public static void update(ChequeStatus cs) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "UPDATE chequeStatus SET id_cheque = ?, id_status = ?, date_change = ?, porteur = ? WHERE id = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, cs.getIdCheque());
            st.setInt(2, cs.getIdStatus());
            st.setDate(3, cs.getDateChange());
            st.setString(4, cs.getPorteur());
            st.setInt(5, cs.getId());

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    // ❌ Supprimer un ChequeStatus
    public static void delete(int id) throws SQLException {

        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM chequeStatus WHERE id = ?";
            st = conn.prepareStatement(sql);

            st.setInt(1, id);

            st.executeUpdate();

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    // 📋 Récupérer tous les ChequeStatus
    public static List<ChequeStatus> findAll() throws SQLException {
        List<ChequeStatus> list = new ArrayList<>();

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM chequeStatus";
            st = conn.prepareStatement(sql);

            rs = st.executeQuery();

            while (rs.next()) {
                list.add(new ChequeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_cheque"),
                    rs.getInt("id_status"),
                    rs.getDate("date_change"),
                    rs.getString("porteur")
                ));
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return list;
    }

    public static List<ChequeStatus> findByIdCheque(int id) throws SQLException {
        List<ChequeStatus> listCS = new ArrayList<>();

        ChequeStatus cs = null;
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM chequeStatus WHERE id_cheque = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, id);

            rs = st.executeQuery();

            while(rs.next()) {
                cs = new ChequeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_cheque"),
                    rs.getInt("id_status"),
                    rs.getDate("date_change"),
                    rs.getString("porteur")
                );
                System.err.println("cs : "+ cs);
                listCS.add(cs);
            }

        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return listCS;
    }

    public static void deleteByIdCheque(int id) throws SQLException {

        ChequeStatus cs = null;
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM chequeStatus WHERE id_cheque = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, id);

            int row = st.executeUpdate();
            System.err.println("row : " + row + "\n");
        } catch (Exception e) {
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

    }
}
