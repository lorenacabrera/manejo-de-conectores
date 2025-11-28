import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.sql.Date;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        JuegoDAO juegoDAO = new JuegoDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        AlquilerDAO alquilerDAO = new AlquilerDAO();

        while (true) {

            System.out.println("\n=== MENÚ GAMEX ===");
            System.out.println("1. Insertar juego");
            System.out.println("2. Listar juegos");
            System.out.println("3. Actualizar juego");
            System.out.println("4. Eliminar juego");
            System.out.println("----------------------");
            System.out.println("5. Insertar cliente");
            System.out.println("6. Listar clientes");
            System.out.println("7. Actualizar cliente");
            System.out.println("8. Eliminar cliente");
            System.out.println("----------------------");
            System.out.println("9. Registrar alquiler");
            System.out.println("10. Listar alquileres");
            System.out.println("11. Registrar devolución");
            System.out.println("----------------------");
            System.out.println("0. Salir");
            System.out.print("Elige opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // JUEGO -------------------
                case 1:
                    System.out.print("Título: ");
                    String t = sc.nextLine();
                    System.out.print("Plataforma: ");
                    String p = sc.nextLine();
                    System.out.print("Género: ");
                    String g = sc.nextLine();

                    Juego nuevo = new Juego(t, p, g, true);
                    juegoDAO.insertarJuego(nuevo);
                    break;

                case 2:
                    for (Juego j : juegoDAO.obtenerTodos()) {
                        System.out.println(j);
                    }
                    break;

                case 3:
                    System.out.print("ID del juego a actualizar: ");
                    int idAct = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo título: ");
                    String nt = sc.nextLine();
                    System.out.print("Nueva plataforma: ");
                    String np = sc.nextLine();
                    System.out.print("Nuevo género: ");
                    String ng = sc.nextLine();

                    Juego act = new Juego(nt, np, ng, true);
                    act.setIdJuego(idAct);
                    juegoDAO.actualizarJuego(act);
                    break;

                case 4:
                    System.out.print("ID del juego a eliminar: ");
                    int idDel = sc.nextInt();
                    juegoDAO.eliminarJuego(idDel);
                    break;

                // CLIENTE -------------------
                case 5:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = sc.nextLine();

                    Cliente cli = new Cliente(nombre, email, tel, 0);
                    clienteDAO.insertarCliente(cli);
                    break;

                case 6:
                    for (Cliente c : clienteDAO.obtenerTodos()) {
                        System.out.println(c);
                    }
                    break;

                case 7:
                    System.out.print("ID del cliente a actualizar: ");
                    int idC = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nn = sc.nextLine();
                    System.out.print("Nuevo email: ");
                    String ne = sc.nextLine();
                    System.out.print("Nuevo teléfono: ");
                    String ntel = sc.nextLine();
                    System.out.print("Alquileres semanales: ");
                    int als = sc.nextInt();

                    Cliente actCli = new Cliente(nn, ne, ntel, als);
                    actCli.setIdCliente(idC);
                    clienteDAO.actualizarCliente(actCli);
                    break;

                case 8:
                    System.out.print("ID del cliente a eliminar: ");
                    int idCl = sc.nextInt();
                    clienteDAO.eliminarCliente(idCl);
                    break;

                // REGISTRAR ALQUILER
                case 9:
                    System.out.print("ID cliente: ");
                    int idClienteAlq = sc.nextInt();
                    System.out.print("ID juego: ");
                    int idJuegoAlq = sc.nextInt();

                    // obtener cliente
                    Cliente cliente = clienteDAO.obtenerPorId(idClienteAlq);

                    if (cliente == null) {
                        System.out.println("❌ Cliente no existe.");
                        break;
                    }

                    // duración del alquiler
                    int dias = (cliente.getAlquileresSemanales() > 1) ? 10 : 3;

                    LocalDate hoy = LocalDate.now();
                    LocalDate limite = hoy.plusDays(dias);

                    Alquiler nuevoAlquiler = new Alquiler(
                            idClienteAlq,
                            idJuegoAlq,
                            Date.valueOf(hoy),
                            Date.valueOf(limite)
                    );

                    alquilerDAO.insertarAlquiler(nuevoAlquiler);
                    break;

// LISTAR
                case 10:
                    alquilerDAO.obtenerTodos().forEach(System.out::println);
                    break;

// REGISTRAR DEVOLUCIÓN
                case 11:
                    System.out.print("ID del alquiler: ");
                    int idA = sc.nextInt();

                    LocalDate dev = LocalDate.now();
                    alquilerDAO.registrarDevolucion(idA, Date.valueOf(dev));
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    System.exit(0);
            }
        }
    }
}
