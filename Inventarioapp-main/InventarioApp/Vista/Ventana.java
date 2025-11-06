package Vista;

import Controlador.Inventario;
import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {
    private Inventario inventario = new Inventario();

    private JTextField txtNombre, txtCantidad, txtLimite;
    private JTextArea txtSalida;

    public Ventana() {
        // ----- Configuración de la ventana -----
        setTitle("Sistema de Inventario");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ----- Título -----
        JLabel lblTitulo = new JLabel("Sistema de Inventario", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitulo, BorderLayout.NORTH);

        // ----- Panel de datos -----
        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 10));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del producto"));
        panelDatos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelDatos.add(txtNombre);
        panelDatos.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        panelDatos.add(txtCantidad);
        panelDatos.add(new JLabel("Límite crítico:"));
        txtLimite = new JTextField("3"); // valor por defecto
        panelDatos.add(txtLimite);

        // ----- Panel de botones -----
        JPanel panelBotones = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btnRegistrar = new JButton("Registrar / Agregar");
        JButton btnVender = new JButton("Vender");
        JButton btnVerInventario = new JButton("Ver Inventario");
        JButton btnVerCritico = new JButton("Ver Stock Crítico");
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnVender);
        panelBotones.add(btnVerInventario);
        panelBotones.add(btnVerCritico);

        // ----- Área de resultados -----
        txtSalida = new JTextArea(12, 50);
        txtSalida.setEditable(false);
        txtSalida.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(txtSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        // ----- Botón de salir -----
        JButton btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> System.exit(0));

        // ----- Estructura principal -----
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.add(panelDatos, BorderLayout.NORTH);
        centro.add(panelBotones, BorderLayout.CENTER);
        centro.add(scroll, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);
        add(btnSalir, BorderLayout.SOUTH);

        // ----- Acciones -----
        btnRegistrar.addActionListener(e -> registrarProducto());
        btnVender.addActionListener(e -> venderProducto());
        btnVerInventario.addActionListener(e -> verInventario());
        btnVerCritico.addActionListener(e -> verStockCritico());
    }

    // ===== MÉTODOS DE ACCIÓN =====

    private void registrarProducto() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrar("⚠️ Ingresa un nombre de producto válido.");
            txtNombre.requestFocus();
            return;
        }
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) {
                mostrar("⚠️ La cantidad debe ser un número mayor que 0.");
                txtCantidad.requestFocus();
                return;
            }
            inventario.registrarProducto(nombre, cantidad);
            mostrar("Se registró/agregó el producto: " + nombre + " (" + cantidad + " unidades).");
        } catch (NumberFormatException ex) {
            mostrar("⚠️ Ingresa una cantidad válida (número entero).");
            txtCantidad.requestFocus();
        }
    }

    private void venderProducto() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrar("⚠️ Ingresa un nombre de producto válido.");
            txtNombre.requestFocus();
            return;
        }
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            if (cantidad <= 0) {
                mostrar("⚠️ La cantidad a vender debe ser un número mayor que 0.");
                txtCantidad.requestFocus();
                return;
            }
            boolean vendido = inventario.venderProducto(nombre, cantidad);
            if (vendido) {
                mostrar("Venta realizada de " + cantidad + " unidades de " + nombre + ".");
            } else {
                mostrar("❌ No hay suficiente stock o el producto no existe.");
            }
        } catch (NumberFormatException ex) {
            mostrar("⚠️ Ingresa una cantidad válida (número entero).");
            txtCantidad.requestFocus();
        }
    }

    private void verInventario() {
        mostrar("\n=== INVENTARIO ACTUAL ===");
        inventario.verInventario(); // imprime también en consola
        mostrar("(Mostrado también en consola)");
    }

    private void verStockCritico() {
        try {
            int limite = Integer.parseInt(txtLimite.getText().trim());
            if (limite <= 0) {
                mostrar("⚠️ El límite crítico debe ser un número mayor que 0.");
                txtLimite.requestFocus();
                return;
            }
            mostrar("\n=== PRODUCTOS CON STOCK CRÍTICO (< " + limite + ") ===");
            inventario.verStockCritico(limite);
            mostrar("(Mostrado también en consola)");
        } catch (NumberFormatException ex) {
            mostrar("⚠️ Ingresa un número válido para el límite crítico.");
            txtLimite.requestFocus();
        }
    }

    private void mostrar(String texto) {
        txtSalida.append(texto + "\n");
        System.out.println(texto); // también imprime en consola
    }
}
