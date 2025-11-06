package test;

import org.junit.Test;
import static org.junit.Assert.*;
import Controlador.Inventario; 
import org.junit.Before;

public class InventarioTest {

    private Inventario inventario;

    @Before
    public void setUp() {
        inventario = new Inventario();
    }

    @Test
    public void testRegistrarProductoNuevo() {
        inventario.registrarProducto("Pan", 10);
        assertTrue("Debe poder vender 5 unidades de Pan", inventario.venderProducto("Pan", 5));
    }

    @Test
    public void testRegistrarProductoExistenteSumaStock() {
        inventario.registrarProducto("Agua", 5);
        inventario.registrarProducto("Agua", 3); // Debe sumar al stock existente
        assertTrue("Debe poder vender las 8 unidades de Agua", inventario.venderProducto("Agua", 8));
    }

    @Test
    public void testVenderProductoConStockSuficiente() {
        inventario.registrarProducto("Leche", 6);
        boolean vendido = inventario.venderProducto("Leche", 4);
        assertTrue("Debe vender con stock suficiente", vendido);
    }

    @Test
    public void testVenderProductoConStockInsuficiente() {
        inventario.registrarProducto("Café", 2);
        boolean vendido = inventario.venderProducto("Café", 5);
        assertFalse("No debe vender más de lo disponible", vendido);
    }

    @Test
    public void testVenderProductoInexistente() {
        boolean vendido = inventario.venderProducto("Chocolate", 1);
        assertFalse("No debe vender un producto inexistente", vendido);
    }
}
