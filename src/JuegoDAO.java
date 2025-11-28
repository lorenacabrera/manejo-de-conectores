import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JuegoDAO {

    // CREATE
    public void insertarJuego(Juego juego) {
        String sql = "INSERT INTO juego(titulo, plataforma, genero, disponible) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, juego.getTitulo());
            pst.setString(2, juego.getPlataforma());
            pst.setString(3, juego.getGenero());
            pst.setBoolean(4, juego.isDisponible());

            pst.executeUpdate();
            System.out.println("✔ Juego insertado correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Juego> obtenerTodos() {
        List<Juego> lista = new ArrayList<>();
        String sql = "SELECT * FROM juego";

        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Juego j = new Juego();
                j.setIdJuego(rs.getInt("id_juego"));
                j.setTitulo(rs.getString("titulo"));
                j.setPlataforma(rs.getString("plataforma"));
                j.setGenero(rs.getString("genero"));
                j.setDisponible(rs.getBoolean("disponible"));

                lista.add(j);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // UPDATE
    public void actualizarJuego(Juego juego) {
        String sql = "UPDATE juego SET titulo=?, plataforma=?, genero=?, disponible=? WHERE id_juego=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, juego.getTitulo());
            pst.setString(2, juego.getPlataforma());
            pst.setString(3, juego.getGenero());
            pst.setBoolean(4, juego.isDisponible());
            pst.setInt(5, juego.getIdJuego());

            pst.executeUpdate();
            System.out.println("✔ Juego actualizado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminarJuego(int id) {
        String sql = "DELETE FROM juego WHERE id_juego=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("✔ Juego eliminado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
