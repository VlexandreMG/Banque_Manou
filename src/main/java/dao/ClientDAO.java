package dao;

import dao.database.BaseAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modele.Client;

public class ClientDAO {

    public static Client findById(int idClient) throws SQLException {
        Client client = null;

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM client WHERE id_client = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, idClient);

            rs = st.executeQuery();

            if (rs.next()) {
                client = new Client(
                    rs.getInt("id_client"),
                    rs.getString("nom_client")
                );
            }

        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return client;
    }

    public static void insert(Client c) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "INSERT INTO client(nom_client, id_compte) VALUES (?, ?)";
            st = conn.prepareStatement(sql);
            st.setString(1, c.getNomClient());

            st.executeUpdate();

        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void update(Client c) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "UPDATE client SET nom_client = ?, id_compte = ? WHERE id_client = ?";
            st = conn.prepareStatement(sql);
            st.setString(1, c.getNomClient());
            st.setInt(3, c.getIdClient());

            st.executeUpdate();

        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static void delete(int idClient) throws SQLException {
        Connection conn = null;
        PreparedStatement st = null;

        try {
            conn = BaseAccess.connect();
            String sql = "DELETE FROM client WHERE id_client = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, idClient);

            st.executeUpdate();

        } finally {
            if (st != null) st.close();
            if (conn != null) conn.close();
        }
    }

    public static List<Client> findAll() throws SQLException {
        List<Client> clients = new ArrayList<>();

        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            conn = BaseAccess.connect();
            String sql = "SELECT * FROM client";
            st = conn.prepareStatement(sql);

            rs = st.executeQuery();

            while (rs.next()) {
                clients.add(new Client(
                    rs.getInt("id_client"),
                    rs.getString("nom_client")
                ));
            }

        } finally {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (conn != null) conn.close();
        }

        return clients;
    }
}
