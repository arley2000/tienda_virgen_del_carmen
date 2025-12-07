package com.example.tienda_virgen_del_carmen;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;

public class HelloController {

    // ===== CABECERA =====
    @FXML
    private Label tituloLabel;

    @FXML
    private Label subtituloLabel;

    @FXML
    private TabPane tabPane;

    // ===== CLIENTE =====
    @FXML
    private TextField documentoField;

    @FXML
    private TextField nombreField;

    @FXML
    private TextField telefonoField;

    @FXML
    private TextField correoField;

    @FXML
    private Label mensajeClienteLabel;

    // ===== VENTA =====
    @FXML
    private TextField documentoVentaField;

    @FXML
    private TextField cantidadVentaField;

    @FXML
    private TextField valorVentaField;

    @FXML
    private Label mensajeVentaLabel;

    // ===== PROVEEDOR =====
    @FXML
    private TextField proveedorNitField;

    @FXML
    private TextField proveedorNombreField;

    @FXML
    private TextField proveedorTelefonoField;

    @FXML
    private TextField proveedorCorreoField;

    @FXML
    private Label mensajeProveedorLabel;

    // ===== COMPRA PROVEEDOR =====
    @FXML
    private TextField proveedorNitCompraField;

    @FXML
    private TextField cantidadCompraField;

    @FXML
    private TextField valorCompraField;

    @FXML
    private Label mensajeCompraProveedorLabel;

    // ===== ACUMULADORES =====
    private double totalVentasHoy = 0.0;
    private double totalVentasMes = 0.0;
    private double totalComprasMes = 0.0;

    @FXML
    private void initialize() {
        if (tituloLabel != null) {
            tituloLabel.setText("Tienda Virgen del Carmen");
        }
        if (subtituloLabel != null) {
            subtituloLabel.setText("Sistema de gestión de la tienda");
        }
    }

    // ===== MENÚ SUPERIOR =====
    @FXML
    private void onMenuClientes() {
        tabPane.getSelectionModel().select(0);
    }

    @FXML
    private void onMenuVentas() {
        tabPane.getSelectionModel().select(1);
    }

    @FXML
    private void onMenuProveedores() {
        tabPane.getSelectionModel().select(2);
    }

    @FXML
    private void onMenuComprasProveedor() {
        tabPane.getSelectionModel().select(3);
    }

    @FXML
    private void onMenuSalir() {
        Platform.exit();
    }

    // ===== BOTÓN RESUMEN =====
    @FXML
    private void onMostrarResumenClick() {
        String mensaje = String.format(
                "Ventas hoy: %.2f%nVentas mes: %.2f%nCompras mes: %.2f%nGanancia mes: %.2f",
                totalVentasHoy,
                totalVentasMes,
                totalComprasMes,
                (totalVentasMes - totalComprasMes)
        );

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Resumen de ventas");
        alerta.setHeaderText("Tienda Virgen del Carmen");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // ===== ACCIONES CLIENTE =====
    @FXML
    private void onRegistrarClienteClick() {
        String doc = documentoField.getText();
        String nombre = nombreField.getText();

        if (doc == null || doc.isBlank() || nombre == null || nombre.isBlank()) {
            mensajeClienteLabel.setText("Documento y nombre son obligatorios.");
            return;
        }

        mensajeClienteLabel.setText("Cliente registrado: " + nombre + " (" + doc + ")");

        documentoField.clear();
        nombreField.clear();
        telefonoField.clear();
        correoField.clear();
    }

    // ===== ACCIONES VENTA =====
    @FXML
    private void onRegistrarVentaClick() {
        try {
            double valor = Double.parseDouble(valorVentaField.getText());
            int cantidad = Integer.parseInt(cantidadVentaField.getText());

            totalVentasHoy += valor;
            totalVentasMes += valor;

            mensajeVentaLabel.setText(
                    "Venta registrada para cliente " + documentoVentaField.getText() +
                            " | Cantidad: " + cantidad +
                            " | Total: " + valor
            );

            documentoVentaField.clear();
            cantidadVentaField.clear();
            valorVentaField.clear();
        } catch (NumberFormatException e) {
            mensajeVentaLabel.setText("Cantidad y valor deben ser numéricos.");
        }
    }

    // ===== ACCIONES PROVEEDOR =====
    @FXML
    private void onRegistrarProveedorClick() {
        String nit = proveedorNitField.getText();
        String nombre = proveedorNombreField.getText();

        if (nit == null || nit.isBlank() || nombre == null || nombre.isBlank()) {
            mensajeProveedorLabel.setText("NIT y nombre son obligatorios.");
            return;
        }

        mensajeProveedorLabel.setText("Proveedor registrado: " + nombre + " (" + nit + ")");

        proveedorNitField.clear();
        proveedorNombreField.clear();
        proveedorTelefonoField.clear();
        proveedorCorreoField.clear();
    }

    // ===== ACCIONES COMPRA PROVEEDOR =====
    @FXML
    private void onRegistrarCompraProveedorClick() {
        try {
            double valor = Double.parseDouble(valorCompraField.getText());
            int cantidad = Integer.parseInt(cantidadCompraField.getText());

            totalComprasMes += valor;

            mensajeCompraProveedorLabel.setText(
                    "Compra registrada al proveedor " + proveedorNitCompraField.getText() +
                            " | Cantidad: " + cantidad +
                            " | Total: " + valor
            );

            proveedorNitCompraField.clear();
            cantidadCompraField.clear();
            valorCompraField.clear();
        } catch (NumberFormatException e) {
            mensajeCompraProveedorLabel.setText("Cantidad y valor deben ser numéricos.");
        }
    }
}
