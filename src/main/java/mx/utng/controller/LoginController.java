package mx.utng.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import mx.utng.App; // Asegúrate de tener este import para setRoot si estás manejando tus vistas así
import mx.utng.dao.UsuarioDAO;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    private UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void ingresar() throws IOException {
        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if (dao.validar(usuario, password)) {
            App.setRoot("principal_paises");
        } else {
            mostrarMensaje("El usuario o la contraseña son incorrectos");
        }
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error de Acceso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}