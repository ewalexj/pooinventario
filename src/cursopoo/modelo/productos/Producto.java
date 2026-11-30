package cursopoo.modelo.productos;

/*
 * =====================================================================
 * Producto  (capa: MODELO)
 * =====================================================================
 * RESPONSABILIDAD
 *   Representa un producto de la tienda tal como existe en la tabla
 *   "producto". Es un objeto de datos (POJO): guarda valores, no sabe
 *   nada de SQL ni de Swing.
 *
 * REGLA DE CAPA
 *   El modelo NO importa nada de java.sql ni de javax.swing.
 *
 * ATRIBUTOS (privados)
 *   - idProd     : identificador (PK). 0 mientras no se haya guardado.
 *   - nombre     : nombre del producto.
 *   - cantidad   : unidades en existencia (stock).
 *   - precioC    : precio de compra (lo que le cuesta a la tienda).
 *   - precioV    : precio de venta (lo que paga el cliente).
 *   - activo     : true si no ha sido dado de baja (baja lógica).
 *
 * MÉTODOS
 *   - Constructor vacío.
 *   - Constructor con todos los campos (útil al leer de la BD).
 *   - Constructor sin id (útil al crear uno nuevo antes de insertarlo).
 *   - Getters y setters de cada atributo.
 *   - getGananciaUnitaria() : precioV - precioC (opcional, ayuda).
 *   - toString()            : devuelve el nombre (así se ve bien en un
 *                             JComboBox o JList).
 *
 * RELACIONES
 *   - Inventario la contiene en una lista.
 *   - DetalleVenta guarda una referencia (o el id) del producto vendido.
 *   - RegistroInventario la lee y escribe en SQLite.
 *   - PanelProductos / DialogoProducto la muestran y editan.
 *
 * TODO (en este orden)
 *   1. Declarar los atributos privados.
 *   2. Escribir los constructores.
 *   3. Generar getters y setters.
 *   4. Sobrescribir toString().
 *   5. (Opcional) getGananciaUnitaria().
 *   6. Probarla en un main de prueba creando un par de objetos.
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

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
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
