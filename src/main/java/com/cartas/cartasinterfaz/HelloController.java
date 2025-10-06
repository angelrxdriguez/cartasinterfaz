package com.cartas.cartasinterfaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
public class HelloController {

    @FXML
    private void abrirVistaCrear(ActionEvent e) {
        try {
            Parent nuevoRoot = FXMLLoader.load(
                    getClass().getResource("/com/cartas/cartasinterfaz/crear.fxml")
            );

            Scene scene = ((Node) e.getSource()).getScene();
            scene.setRoot(nuevoRoot);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    @FXML private TextField txtNombre;
    @FXML private TextField txtVida;
    @FXML private TextField txtAtaque;
    @FXML private TextField txtImagen;
    @FXML private Button btnCrear;
//dano
    @FXML
    private void onCrear(ActionEvent e) {
        String nombre = safe(txtNombre.getText());
        String vidaStr = safe(txtVida.getText());
        String ataqueStr = safe(txtAtaque.getText());
        String imagen = safe(txtImagen.getText());

        if (nombre.isBlank()) {
            alert(Alert.AlertType.WARNING, "Falta el nombre", "Introduce el nombre.");
            txtNombre.requestFocus();
            return;
        }
        Integer vida = parseEntero(vidaStr, "vida");
        if (vida == null) return;

        Integer ataque = parseEntero(ataqueStr, "daño");
        if (ataque == null) return;

        try {
            long id = DB.insertarCarta(nombre, vida, ataque, imagen);
            alert(Alert.AlertType.INFORMATION, "Carta creada",
                    "Se creó la carta con ID " + id);
            limpiarCampos();
        } catch (Exception ex) {
            ex.printStackTrace();
            alert(Alert.AlertType.ERROR, "Error al guardar",
                    "No se pudo insertar en la base de datos:\n" + ex.getMessage());
        }
    }

    private Integer parseEntero(String val, String campo) {
        try {
            return Integer.parseInt(val.trim());
        } catch (Exception ex) {
            alert(Alert.AlertType.WARNING, "Valor inválido",
                    "El campo '" + campo + "' debe ser un número entero.");
            return null;
        }
    }

    private void limpiarCampos() {

    }

    private void alert(Alert.AlertType type, String titulo, String msg) {
        Alert a = new Alert(type);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private String safe(String s) {
        return s == null ? "" : s.trim();
    }
}
