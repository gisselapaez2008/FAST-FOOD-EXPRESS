
package app;

import java.util.Scanner;

import service.CarritoService;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        CarritoService servicio = new CarritoService();

        int opcion = -1;

        System.out.println("================================");
        System.out.println("       FAST FOOD EXPRESS");
        System.out.println("     CARRITO DE COMIDAS");
        System.out.println("================================");

        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Mostrar catalogo");
            System.out.println("2. Buscar producto");
            System.out.println("3. Agregar al carrito");
            System.out.println("4. Modificar cantidad");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Mostrar carrito");
            System.out.println("7. Calcular total");
            System.out.println("8. Confirmar pedido");
            System.out.println("0. Salir");

            System.out.print("\nSeleccione una opcion: ");

            try {

                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1:
                        servicio.mostrarCatalogo();
                        break;

                    case 2:
                        System.out.print("Nombre del producto: ");
                        String nombre = teclado.nextLine();

                        servicio.buscarProducto(nombre);
                        break;

                    case 3:
                        servicio.mostrarCatalogo();

                        System.out.print("ID del producto: ");
                        int idAgregar = Integer.parseInt(
                            teclado.nextLine()
                        );

                        System.out.print("Cantidad: ");
                        int cantidadAgregar = Integer.parseInt(
                            teclado.nextLine()
                        );

                        servicio.agregarAlCarrito(
                            idAgregar, cantidadAgregar
                        );
                        break;

                    case 4:
                        servicio.mostrarCarrito();

                        System.out.print("ID del producto: ");
                        int idModificar = Integer.parseInt(
                            teclado.nextLine()
                        );

                        System.out.print("Nueva cantidad: ");
                        int nuevaCantidad = Integer.parseInt(
                            teclado.nextLine()
                        );

                        servicio.modificarCantidad(
                            idModificar, nuevaCantidad
                        );
                        break;

                    case 5:
                        servicio.mostrarCarrito();

                        System.out.print("ID del producto: ");
                        int idEliminar = Integer.parseInt(
                            teclado.nextLine()
                        );

                        servicio.eliminarDelCarrito(idEliminar);
                        break;

                    case 6:
                        servicio.mostrarCarrito();
                        break;

                    case 7:
                        System.out.println(
                            "Total de la compra: $" +
                            String.format(
                                "%.0f", servicio.calcularTotal()
                            )
                        );
                        break;

                    case 8:
                        servicio.confirmarPedido();
                        break;

                    case 0:
                        System.out.println(
                            "Gracias por utilizar FAST FOOD EXPRESS."
                        );
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                    "Error: debe ingresar un numero valido."
                );

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);

        teclado.close();
    }
}
