public class Cliente {

    private int idCliente;
    private String nombre;
    private String email;
    private String telefono;
    private int alquileresSemanales;

    public Cliente() {}

    public Cliente(String nombre, String email, String telefono, int alquileresSemanales) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.alquileresSemanales = alquileresSemanales;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getAlquileresSemanales() {
        return alquileresSemanales;
    }

    public void setAlquileresSemanales(int alquileresSemanales) {
        this.alquileresSemanales = alquileresSemanales;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", alquileresSemanales=" + alquileresSemanales +
                '}';
    }
}
