import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import java.util.ArrayList;
import java.util.List;


public class AlquilerDAO {

    // Crear nuevo alquiler
    public void insertarAlquiler(Alquiler a) {
        String sql = "INSERT INTO alquiler(id_cliente, id_juego, fecha_alquiler, fecha_limite) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, a.getIdCliente());
            pst.setInt(2, a.getIdJuego());
            pst.setDate(3, a.getFechaAlquiler());
            pst.setDate(4, a.getFechaLimite());

            pst.executeUpdate();
            System.out.println("✔ Alquiler registrado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar todos los alquileres
    public List<Alquiler> obtenerTodos() {
        List<Alquiler> lista = new ArrayList<>();
        String sql = "SELECT * FROM alquiler";

        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Alquiler a = new Alquiler();
                a.setIdAlquiler(rs.getInt("id_alquiler"));
                a.setIdCliente(rs.getInt("id_cliente"));
                a.setIdJuego(rs.getInt("id_juego"));
                a.setFechaAlquiler(rs.getDate("fecha_alquiler"));
                a.setFechaLimite(rs.getDate("fecha_limite"));
                a.setFechaDevolucion(rs.getDate("fecha_devolucion"));
                a.setCostoRetraso(rs.getDouble("costo_retraso"));

                lista.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Registrar devolución
    public void registrarDevolucion(int idAlquiler, Date fechaDevolucion) {
        String sql = "UPDATE alquiler SET fecha_devolucion=?, costo_retraso=? WHERE id_alquiler=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Obtener alquiler
            Alquiler a = obtenerPorId(idAlquiler);
            if (a == null) {
                System.out.println("❌ Alquiler no encontrado.");
                return;
            }

            // Cálculo del retraso
            long diasRetraso = 0;
            if (fechaDevolucion.after(a.getFechaLimite())) {
                diasRetraso = ChronoUnit.DAYS.between(
                        a.getFechaLimite().toLocalDate(),
                        fechaDevolucion.toLocalDate()
                );
            }

            double costo = diasRetraso * 2.0; // 2€ por día

            pst.setDate(1, fechaDevolucion);
            pst.setDouble(2, costo);
            pst.setInt(3, idAlquiler);

            pst.executeUpdate();

            System.out.println("✔ Devolución registrada. Retraso: " + diasRetraso + " días. Costo: " + costo + "€");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Obtener alquiler por id
    public Alquiler obtenerPorId(int id) {
        String sql = "SELECT * FROM alquiler WHERE id_alquiler=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Alquiler a = new Alquiler();
                a.setIdAlquiler(rs.getInt("id_alquiler"));
                a.setIdCliente(rs.getInt("id_cliente"));
                a.setIdJuego(rs.getInt("id_juego"));
                a.setFechaAlquiler(rs.getDate("fecha_alquiler"));
                a.setFechaLimite(rs.getDate("fecha_limite"));
                a.setFechaDevolucion(rs.getDate("fecha_devolucion"));
                a.setCostoRetraso(rs.getDouble("costo_retraso"));
                return a;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}

