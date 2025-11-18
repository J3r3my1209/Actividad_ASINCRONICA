import java.util.ArrayList;
import java.util.Scanner;

public class GestionPrecios {
    private static ArrayList<Double> precios = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> ingresarPrecio();
                case 2 -> mostrarPrecios();
                case 3 -> precioMasAlto();
                case 4 -> precioMasBajo();
                case 5 -> preciosIguales();
                case 6 -> buscarPrecio();
                case 7 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("===== MENÚ DE PRECIOS INMOBILIARIOS =====");
        System.out.println("1. Ingresar precio");
        System.out.println("2. Mostrar todos los precios");
        System.out.println("3. Mostrar precio más alto");
        System.out.println("4. Mostrar precio más bajo");
        System.out.println("5. Mostrar precios iguales");
        System.out.println("6. Buscar un precio específico");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void ingresarPrecio() {
        System.out.print("Ingrese un precio: ");
        double precio = sc.nextDouble();
        if (precio > 0) {
            precios.add(precio);
            System.out.println("Precio agregado correctamente.");
        } else {
            System.out.println("El precio debe ser mayor que cero.");
        }
    }

    private static void mostrarPrecios() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
        } else {
            System.out.println("Lista de precios:");
            for (double p : precios) {
                System.out.println(p);
            }
        }
    }

    private static void precioMasAlto() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }
        double max = precios.get(0);
        for (double p : precios) {
            if (p > max) max = p;
        }
        System.out.println("El precio más alto es: " + max);
    }

    private static void precioMasBajo() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }
        double min = precios.get(0);
        for (double p : precios) {
            if (p < min) min = p;
        }
        System.out.println("El precio más bajo es: " + min);
    }

    private static void preciosIguales() {
        if (precios.isEmpty()) {
            System.out.println("No existen precios registrados.");
            return;
        }
        System.out.print("Ingrese el precio a comparar: ");
        double valor = sc.nextDouble();
        int count = 0;
        for (double p : precios) {
            if (p == valor) count++;
        }
        if (count > 0) {
            System.out.println("El precio " + valor + " aparece " + count + " veces.");
        } else {
            System.out.println("No existen precios iguales a " + valor);
        }
    }

    private static void buscarPrecio() {
        System.out.print("Ingrese el precio a buscar: ");
        double valor = sc.nextDouble();
        if (precios.contains(valor)) {
            System.out.println("El precio " + valor + " sí existe en la lista.");
        } else {
            System.out.println("El precio " + valor + " no se encuentra.");
        }
    }
}
