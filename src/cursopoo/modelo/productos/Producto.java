package cursopoo.modelo.productos;

/*
 * =====================================================================
 * UTM
 * Autor: Jairo Alexander Gomez Ortiz
 * Proyecto: Inventario
 * Fecha: 30/11/2026
 *
 * RESPONSABILIDAD
 *   Representa un producto de la tienda tal como existe en la tabla
 *   "producto". Es un objeto de datos (POJO): guarda valores, no sabe
 *   nada de SQL ni de Swing.
 * =====================================================================
 */
public class Producto {
    private int idProducto;
    private String nombre;
    private int cantidad;
    private double precioC;
    private double precioV;
    private boolean activo = true;

    public Producto() {
        
    }

    // Para un producto NUEVO (aún sin id). Siempre empieza activo.
    public Producto(String nombre, int cantidad, double precioC, double precioV) {
        setNombre(nombre);
        setCantidad(cantidad);
        setPrecioC(precioC);
        setPrecioV(precioV);
    }

    // Para un producto que viene de la base de datos (ya tiene id).
    public Producto(int idProducto, String nombre, int cantidad, double precioC, double precioV, boolean activo) {
        setIdProducto(idProducto);
        setNombre(nombre);
        setCantidad(cantidad);
        setPrecioC(precioC);
        setPrecioV(precioV);
        setActivo(activo);
    }

    @Override
    public String toString() {
        return nombre;
    }

    // Retorna la ganancia (o pérdida, si es negativa) de una unidad
    public double getGananciaUnitaria() {
        return precioV - precioC;
    }

    // Getters y setters con validaciones y excepciones

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        if (idProducto < 0)
            throw new IllegalArgumentException("No se permiten ids negativos");
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("No se aceptan nombres en blanco o null");
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0)
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        this.cantidad = cantidad;
    }

    public double getPrecioC() {
        return precioC;
    }

    public void setPrecioC(double precioC) {
        if (precioC < 0)
            throw new IllegalArgumentException("El precio de compra no puede ser negativo");
        this.precioC = precioC;
    }

    public double getPrecioV() {
        return precioV;
    }

    public void setPrecioV(double precioV) {
        if (precioV < 0)
            throw new IllegalArgumentException("El precio de venta no puede ser negativo");
        this.precioV = precioV;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
