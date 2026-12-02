package cursopoo.modelo.ganancias;

/*
 * =====================================================================
 * UTM
 * Autor: Jairo Alexander Gomez Ortiz
 * Proyecto: Inventario
 * Fecha: 02/12/2026
 *
 * RESPONSABILIDAD
 *   Registro de la ganancia obtenida en una venta (tabla "ganancia").
 *   Solo GUARDA el monto ya calculado: lo calcula Venta.getGananciaTotal()
 *   como la suma de (precioV - precioC) * cantidad de sus detalles, y
 *   ServicioVenta lo inserta dentro de la transacción de la venta.
 * =====================================================================
 */
public class Ganancia {
    private int idGanancia;
    private int idVenta;
    private String fecha;       // formato "yyyy-MM-dd HH:mm:ss" (TEXT en SQLite)
    private double ganancia;    // puede ser negativa si se vendió con pérdida

    public Ganancia() {

    }

    // Para una ganancia NUEVA (aún sin id): la usa ServicioVenta al registrar la venta.
    public Ganancia(int idVenta, String fecha, double ganancia) {
        setIdVenta(idVenta);
        setFecha(fecha);
        setGanancia(ganancia);
    }

    // Para una ganancia que viene de la base de datos (ya tiene id).
    public Ganancia(int idGanancia, int idVenta, String fecha, double ganancia) {
        setIdGanancia(idGanancia);
        setIdVenta(idVenta);
        setFecha(fecha);
        setGanancia(ganancia);
    }

    @Override
    public String toString() {
        return "Venta " + idVenta + " (" + fecha + "): $" + ganancia;
    }

    // Getters y setters con validaciones y excepciones

    public int getIdGanancia() {
        return idGanancia;
    }

    public void setIdGanancia(int idGanancia) {
        if (idGanancia < 0)
            throw new IllegalArgumentException("No se permiten ids negativos");
        this.idGanancia = idGanancia;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        if (idVenta <= 0)
            throw new IllegalArgumentException("La ganancia debe pertenecer a una venta válida (id mayor a 0)");
        this.idVenta = idVenta;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        if (fecha == null || fecha.isBlank())
            throw new IllegalArgumentException("La fecha no puede estar vacía");
        this.fecha = fecha;
    }

    public double getGanancia() {
        return ganancia;
    }

    // Sin validación de signo: una venta con pérdida da ganancia negativa.
    public void setGanancia(double ganancia) {
        this.ganancia = ganancia;
    }
}
