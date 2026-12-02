package cursopoo.modelo.productos;

import java.util.ArrayList;

/*
 * =====================================================================
 * UTM
 * Autor: Jairo Alexander Gomez Ortiz
 * Proyecto: Inventario
 * Fecha: 01/12/2026
 *
 * RESPONSABILIDAD
 *   Agrupa la colección de productos de la tienda en memoria y ofrece
 *   operaciones de consulta sobre ella (buscar, filtrar, totales).
 *   No guarda nada en la BD por sí misma: eso es trabajo de
 *   RegistroInventario.
 * =====================================================================
 */
public class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public Producto buscarPorId(int idProducto) {
        for (Producto p : productos) {
            if (p.getIdProducto() == idProducto)
                return p;
        }
        return null;
    }

    public ArrayList<Producto> buscarPorNombre(String nombre) {
        ArrayList<Producto> resultado = new ArrayList<>();

        if (nombre == null)
            throw new IllegalArgumentException("No se pueden buscar nombres vacios o null");

        for (Producto p : productos) {
            if (p.getNombre() == null)
                continue;

            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                resultado.add(p);
        }
        return resultado;
    }

    public double getGananciaPotencial() {
        double gananciaPotencial = 0;

        for (Producto p : productos) {
            gananciaPotencial += (p.getPrecioV() - p.getPrecioC()) * p.getCantidad();
        }

        return gananciaPotencial;
    }

    public double getValorInventarioVenta() {
        double valor = 0;

        for (Producto p : productos) {
            valor += p.getPrecioV() * p.getCantidad();
        }

        return valor;
    }

    public double getValorInventarioCompra() {
        double valor = 0;

        for (Producto p : productos) {
            valor += p.getPrecioC() * p.getCantidad();
        }

        return valor;
    }

    // Getters y setters
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        if (productos == null)
            throw new IllegalArgumentException("No se puede poner un inventario null (nulo)");
        this.productos = productos;
    }
}
