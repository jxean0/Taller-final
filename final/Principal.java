import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    private static ArrayList<Producto> listaProductos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean continuar = true;
        int opcion;

        while (continuar) {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                registrarProducto();
            } else if (opcion == 2) {
                mostrarTodosLosProductos();
            } else if (opcion == 3) {
                buscarProductoPorId();
            } else if (opcion == 4) {
                modificarProducto();
            } else if (opcion == 5) {
                eliminarProducto();
            } else if (opcion == 6) {
                continuar = false;
                System.out.println("Saliendo del sistema.");
                break;
            } else {
                System.out.println("Opción no válida.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("GESTIÓN DE INVENTARIO");
        System.out.println("1. Registrar un producto");
        System.out.println("2. Mostrar todos los productos");
        System.out.println("3. Buscar producto por ID");
        System.out.println("4. Actualizar un producto");
        System.out.println("5. Eliminar un producto");
        System.out.println("6. Salir del sistema");
        System.out.print("Ingrese una opción: ");
    }
    
    private static Producto encontrarProductoPorId(int idBuscar) {
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            if (p.getId() == idBuscar) {
                return p;
            }
        }
        return null;
    }
    private static void registrarProducto() {
        System.out.print("Ingrese el ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Ingrese Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese Precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese Cantidad en Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        Producto nuevoProd = new Producto(id, nombre, precio, stock);
        listaProductos.add(nuevoProd);
        System.out.println("Producto registrado exitosamente.");
    }

    private static void mostrarTodosLosProductos() {
        System.out.println("LISTA DE PRODUCTOS");
        if (listaProductos.size() > 0) {
            for (int i = 0; i < listaProductos.size(); i++) {
                Producto p = listaProductos.get(i);
                System.out.println("ID: " + p.getId() + " | Nombre: " + p.getNombre() + " | Precio: " + p.getPrecio() + " | Stock: " + p.getCantidadEnStock());
            }
        } else {
            System.out.println("La lista está vacía.");
        }
    }

    private static void buscarProductoPorId() {
        System.out.print("Ingrese el ID del producto a buscar: ");
        int idBuscar = scanner.nextInt();
        scanner.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            if (p.getId() == idBuscar) {
                System.out.println("Producto encontrado: Nombre: " + p.getNombre() + " | Precio: " + p.getPrecio());
                encontrado = true;
                break;
            }
        }

        if (encontrado == false) {
            System.out.println("No se encontró ningún producto con ese ID.");
        }
    }

    private static void modificarProducto() {
        System.out.print("Ingrese el ID del producto a modificar: ");
        int idModificar = scanner.nextInt();
        scanner.nextLine();

        Producto productoEncontrado = null;
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            if (p.getId() == idModificar) {
                productoEncontrado = p;
                break;
            }
        }

        if (productoEncontrado != null) {
            System.out.println("Producto actual: " + productoEncontrado.getNombre());
            System.out.println("¿Qué desea actualizar? (1. Nombre, 2. Precio, 3. Stock)");
            System.out.print("Ingrese opción: ");
            int opcionActualizar = scanner.nextInt();
            scanner.nextLine();

            if (opcionActualizar == 1) {
                System.out.print("Nuevo nombre: ");
                String nuevoNombre = scanner.nextLine();
                productoEncontrado.setNombre(nuevoNombre);
            } else if (opcionActualizar == 2) {
                System.out.print("Nuevo precio: ");
                double nuevoPrecio = scanner.nextDouble();
                scanner.nextLine();
                productoEncontrado.setPrecio(nuevoPrecio);
            } else if (opcionActualizar == 3) {
                System.out.print("Nuevo stock: ");
                int nuevoStock = scanner.nextInt();
                scanner.nextLine();
                productoEncontrado.setCantidadEnStock(nuevoStock);
            }
            System.out.println("Producto actualizado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private static void eliminarProducto() {
        System.out.print("Ingrese el ID del producto a eliminar: ");
        int idEliminar = scanner.nextInt();
        scanner.nextLine();

        Producto productoParaBorrar = null;
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            if (p.getId() == idEliminar) {
                productoParaBorrar = p;
                break;
            }
        }

        if (productoParaBorrar != null) {
            listaProductos.remove(productoParaBorrar);
            System.out.println("Producto eliminado exitosamente.");
        } else {
            System.out.println("Producto no encontrado con ese ID.");
        }
    }
}