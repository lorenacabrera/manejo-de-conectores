import java.sql.Date;

public class Alquiler {

    private int idAlquiler;
    private int idCliente;
    private int idJuego;

    private Date fechaAlquiler;
    private Date fechaLimite;
    private Date fechaDevolucion;

    private double costoRetraso;

    public Alquiler() {}

    public Alquiler(int idCliente, int idJuego, Date fechaAlquiler, Date fechaLimite) {
        this.idCliente = idCliente;
        this.idJuego = idJuego;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaLimite = fechaLimite;
        this.fechaDevolucion = null;
        this.costoRetraso = 0;
    }

    public int getIdAlquiler() {
        return idAlquiler;
    }

    public void setIdAlquiler(int idAlquiler) {
        this.idAlquiler = idAlquiler;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(int idJuego) {
        this.idJuego = idJuego;
    }

    public Date getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(Date fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public Date getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(Date fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getCostoRetraso() {
        return costoRetraso;
    }

    public void setCostoRetraso(double costoRetraso) {
        this.costoRetraso = costoRetraso;
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "idAlquiler=" + idAlquiler +
                ", idCliente=" + idCliente +
                ", idJuego=" + idJuego +
                ", fechaAlquiler=" + fechaAlquiler +
                ", fechaLimite=" + fechaLimite +
                ", fechaDevolucion=" + fechaDevolucion +
                ", costoRetraso=" + costoRetraso +
                '}';
    }
}
