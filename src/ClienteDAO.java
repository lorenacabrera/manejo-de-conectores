import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // CREATE
    public void insertarCliente(Cliente c) {

        String sql = "INSERT INTO cliente(nombre, email, telefono, alquileres_semanales) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, c.getNombre());
            pst.setString(2, c.getEmail());
            pst.setString(3, c.getTelefono());
            pst.setInt(4, c.getAlquileresSemanales());

            pst.executeUpdate();
            System.out.println("✔ Cliente insertado correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL

    public Cliente obtenerPorId(int idCliente) {
        String sql = "SELECT * FROM cliente WHERE id_cliente=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idCliente);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setEmail(rs.getString("email"));
                c.setTelefono(rs.getString("telefono"));
                c.setAlquileresSemanales(rs.getInt("alquileres_semanales"));
                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Cliente> obtenerTodos() {

        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setEmail(rs.getString("email"));
                c.setTelefono(rs.getString("telefono"));
                c.setAlquileresSemanales(rs.getInt("alquileres_semanales"));

                lista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // UPDATE
    public void actualizarCliente(Cliente c) {
        String sql = "UPDATE cliente SET nombre=?, email=?, telefono=?, alquileres_semanales=? WHERE id_cliente=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, c.getNombre());
            pst.setString(2, c.getEmail());
            pst.setString(3, c.getTelefono());
            pst.setInt(4, c.getAlquileresSemanales());
            pst.setInt(5, c.getIdCliente());

            pst.executeUpdate();
            System.out.println("✔ Cliente actualizado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminarCliente(int id) {
        String sql = "DELETE FROM cliente WHERE id_cliente=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("✔ Cliente eliminado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
