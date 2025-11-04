package gestores;

import java.sql.*;

public class GestorMigracion {
    public void crearTablas(Connection conOriginal, Connection conDestino) {
        try {
            DatabaseMetaData meta = conOriginal.getMetaData();
            ResultSet tablas = meta.getTables(null, null, "%", new String[]{"TABLE"});
            while (tablas.next()) {
                String nombreTabla = tablas.getString("TABLE_NAME");
                if (nombreTabla.equalsIgnoreCase("Juego_GameCube")) {
                    Statement stmt = conOriginal.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM " + nombreTabla + " LIMIT 1");
                    ResultSetMetaData metaRs = rs.getMetaData();
                    StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS Juego_PlayStation2 (");
                    for (int i = 1; i <= metaRs.getColumnCount(); i++) {
                        sql.append(metaRs.getColumnName(i)).append(" ");
                        sql.append(metaRs.getColumnTypeName(i));
                        if (i < metaRs.getColumnCount()) sql.append(", ");
                    }
                    sql.append(")");
                    Statement stmtDest = conDestino.createStatement();
                    stmtDest.execute(sql.toString());
                    stmtDest.close();
                    rs.close();
                    stmt.close();
                }
            }
            tablas.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void pasarDatos(Connection conOriginal, Connection conDestino) {
        try {
            Statement stmt = conOriginal.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Juego_GameCube");
            PreparedStatement ps = conDestino.prepareStatement("INSERT INTO Juego_PlayStation2 VALUES (?, ?, ?, ?, ?, ?, ?)");
            while (rs.next()) {
                for (int i = 1; i <= 7; i++) ps.setObject(i, rs.getObject(i));
                ps.executeUpdate();
            }
            ps.close();
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
