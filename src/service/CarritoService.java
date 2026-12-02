
package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import model.Producto;
import model.Carrito;

public class CarritoService {

    private List<Producto> catalogo;
    private Carrito carrito;

    public CarritoService() {

        catalogo = new ArrayList<>();
        carrito = new Carrito();

        catalogo.add(new Producto(1, "Hamburguesa", 15000));
        catalogo.add(new Producto(2, "Perro caliente", 12000));
        catalogo.add(new Producto(3, "Salchipapa", 18000));
        catalogo.add(new Producto(4, "Papas fritas", 8000));
        catalogo.add(new Producto(5, "Gaseosa", 5000));
        catalogo.add(new Producto(6, "Mazorcada", 16000));
    }

    public void mostrarCatalogo() {

        System.out.println("\n===== CATALOGO =====");

        for (Producto producto : catalogo) {
            producto.mostrarInformacion();
        }
    }

    public void buscarProducto(String nombre) {

        boolean encontrado = false;

        for (Producto producto : catalogo) {

            if (producto.getNombre().toLowerCase()
                    .contains(nombre.toLowerCase())) {

                producto.mostrarInformacion();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no encontrado.");
        }
    }

    public void agregarAlCarrito(int id, int cantidad) {

        Producto producto = buscarPorId(id);

        if (producto == null) {
            throw new IllegalArgumentException(
                "El producto no existe."
            );
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero."
            );
        }

        carrito.agregarProducto(id, cantidad);

        System.out.println("Producto agregado correctamente.");
    }

    public void modificarCantidad(int id, int cantidad) {

        carrito.modificarCantidad(id, cantidad);

        System.out.println("Cantidad modificada correctamente.");
    }

    public void eliminarDelCarrito(int id) {

        if (!carrito.getProductos().containsKey(id)) {
            System.out.println("El producto no esta en el carrito.");
            return;
        }

        carrito.eliminarProducto(id);

        System.out.println("Producto eliminado correctamente.");
    }

    public void mostrarCarrito() {

        if (carrito.estaVacio()) {
            System.out.println("\nEl carrito esta vacio.");
            return;
        }

        System.out.println("\n===== MI CARRITO =====");

        for (Map.Entry<Integer, Integer> entrada :
                carrito.getProductos().entrySet()) {

            Producto producto = buscarPorId(entrada.getKey());
            int cantidad = entrada.getValue();

            double subtotal = producto.getPrecio() * cantidad;

            System.out.println(
                producto.getNombre() +
                " | Cantidad: " + cantidad +
                " | Subtotal: $" +
                String.format("%.0f", subtotal)
            );
        }

        System.out.println(
            "TOTAL: $" + String.format("%.0f", calcularTotal())
        );
    }

    public double calcularTotal() {

        double total = 0;

        for (Map.Entry<Integer, Integer> entrada :
                carrito.getProductos().entrySet()) {

            Producto producto = buscarPorId(entrada.getKey());

            total += producto.getPrecio() * entrada.getValue();
        }

        return total;
    }

    public void confirmarPedido() {

        if (carrito.estaVacio()) {
            System.out.println("No hay productos para confirmar.");
            return;
        }

        System.out.println("\n===== CONFIRMACION DEL PEDIDO =====");

        mostrarCarrito();

        System.out.println("\nPedido confirmado correctamente.");
        System.out.println("Gracias por comprar en FAST FOOD EXPRESS.");

        carrito.vaciar();
    }

    private Producto buscarPorId(int id) {

        for (Producto producto : catalogo) {

            if (producto.getId() == id) {
                return producto;
            }
        }

        return null;
    }
}

