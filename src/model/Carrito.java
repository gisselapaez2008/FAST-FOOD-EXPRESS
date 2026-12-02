
package model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Carrito {

    private Map<Integer, Integer> productos;

    public Carrito() {
        productos = new LinkedHashMap<>();
    }

    public void agregarProducto(int id, int cantidad) {
        productos.put(
            id,
            productos.getOrDefault(id, 0) + cantidad
        );
    }

    public void modificarCantidad(int id, int cantidad) {
        if (!productos.containsKey(id)) {
            throw new IllegalArgumentException(
                "El producto no esta en el carrito."
            );
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero."
            );
        }

        productos.put(id, cantidad);
    }

    public void eliminarProducto(int id) {
        productos.remove(id);
    }

    public Map<Integer, Integer> getProductos() {
        return productos;
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }

    public void vaciar() {
        productos.clear();
    }
}
