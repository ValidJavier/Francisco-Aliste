package Controlador;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();

    public void registrarProducto(String nombre, int cantidad) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                p.agregarStock(cantidad);
                return;
            }
        }
        productos.add(new Producto(nombre, cantidad));
    }

    public boolean venderProducto(String nombre, int cantidad) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p.restarStock(cantidad);
            }
        }
        return false;
    }

    public void verInventario() {
        if (productos.isEmpty()) {
            System.out.println("Inventario vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    public void verStockCritico(int limite) {
        boolean hayCriticos = false;
        for (Producto p : productos) {
            if (p.getStock() < limite) {
                System.out.println(p.getNombre() + ": " + p.getStock() + " unidades (CRÍTICO)");
                hayCriticos = true;
            }
        }
        if (!hayCriticos) {
            System.out.println("No hay productos en estado crítico.");
        }
    }
}