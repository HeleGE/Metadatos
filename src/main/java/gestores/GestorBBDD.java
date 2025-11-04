package gestores;

import modelo.Juego;
import java.sql.*;

public class GestorBBDD {
    private Connection con;

    public GestorBBDD(Connection con) {
        this.con = con;
    }

    public void insertarJuego(Juego j) {
        try {
            con.setAutoCommit(false);
            if (j.getTitle().equalsIgnoreCase("God of War")) {
                con.rollback();
                return;
            }
            PreparedStatement ps = con.prepareStatement("INSERT INTO Juego_GameCube (Title, Developer, Publisher, Europe__PAL, Japan, North_America) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDeveloper());
            ps.setString(3, j.getPublisher());
            ps.setString(4, j.getEurope());
            ps.setString(5, j.getJapan());
            ps.setString(6, j.getNorthAmerica());
            ps.executeUpdate();
            con.commit();
            ps.close();
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    public void modificarJuego(Juego j) {
        try {
            con.setAutoCommit(false);
            if (j.getPublisher().equalsIgnoreCase("Sony")) {
                con.rollback();
                return;
            }
            PreparedStatement ps = con.prepareStatement("UPDATE Juego_GameCube SET Title=?, Developer=?, Publisher=?, Europe__PAL=?, Japan=?, North_America=? WHERE ID_Game=?");
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDeveloper());
            ps.setString(3, j.getPublisher());
            ps.setString(4, j.getEurope());
            ps.setString(5, j.getJapan());
            ps.setString(6, j.getNorthAmerica());
            ps.setInt(7, j.getId());
            ps.executeUpdate();
            con.commit();
            ps.close();
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    public void juegosPorCompañía() {
        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT Publisher, COUNT(*) FROM Juego_GameCube GROUP BY Publisher");
            while (rs.next()) System.out.println(rs.getString(1) + ": " + rs.getInt(2));
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
