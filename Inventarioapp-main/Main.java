import Controlador.Inventario;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Vender producto");
            System.out.println("3. Ver inventario");
            System.out.println("4. Ver stock crítico");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            String entrada = scanner.nextLine();
            int opcion;

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Opción inválida. Intenta nuevamente.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = Integer.parseInt(scanner.nextLine());
                    inventario.registrarProducto(nombre, cantidad);
                    break;
                case 2:
                    System.out.print("Nombre del producto: ");
                    nombre = scanner.nextLine();
                    System.out.print("Cantidad a vender: ");
                    cantidad = Integer.parseInt(scanner.nextLine());
                    boolean vendido = inventario.venderProducto(nombre, cantidad);
                    if (vendido) {
                        System.out.println("✅ Venta realizada.");
                    } else {
                        System.out.println("❌ No hay suficiente stock o el producto no existe.");
                    }
                    break;
                case 3:
                    inventario.verInventario();
                    break;
                case 4:
                    System.out.print("Límite de stock crítico: ");
                    int limite = Integer.parseInt(scanner.nextLine());
                    inventario.verStockCritico(limite);
                    break;
                case 5:
                    salir = true;
                    System.out.println("👋 ¡Hasta luego!");
                    break;
                default:
                    System.out.println("⚠️ Opción inválida.");
            }
        }

        scanner.close();
    }
}