package cl.duoc.playstation.controller;

import cl.duoc.playstation.model.Cliente;
import cl.duoc.playstation.repository.ClienteRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class NuevoClienteController {

    @FXML private TextField txtNombre;
    @FXML private Label lblResultado;

    // Si usas Repository (como pide la pauta), instancialo aquí:
    private final ClienteRepository clienteRepository = new ClienteRepository();

    @FXML
    private void handleGuardar(ActionEvent event) {
        String nombre = txtNombre.getText();
        try {
            // Intenta guardar mediante el Repository/DAO (si falla o está repetido, lanzará la excepción)
            Cliente clienteGuardado = clienteRepository.guardar(nombre);

            // Si se guardó con éxito (Azul eléctrico PlayStation):
            txtNombre.clear();
            lblResultado.setStyle("-fx-text-fill: #0070D1; -fx-font-weight: bold;");
            lblResultado.setText("¡Jugador '" + clienteGuardado.getNombre() + "' registrado con éxito en PlayStation Care!");
            txtNombre.requestFocus(); // Mantiene el cursor en el campo para seguir agregando

        } catch (IllegalArgumentException e) {
            // Captura errores de validación (nombre vacío o duplicado)
            lblResultado.setStyle("-fx-text-fill: #DC2626; -fx-font-weight: bold;");
            lblResultado.setText(e.getMessage());

        } catch (Exception e) {
            // Captura errores de conexión o escritura en la base de datos MySQL
            lblResultado.setStyle("-fx-text-fill: #DC2626; -fx-font-weight: bold;");
            lblResultado.setText("Error al guardar el cliente en la base de datos.");
        }
    }

    @FXML
    private void handleCancelar(ActionEvent event) {
        volverATabla(event);
    }

    private void volverATabla(ActionEvent event) {
        try {
            // Ajusta esta ruta al nombre exacto de tu ventana principal (ej: ventana1.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/playstation/view/ventana1.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("PlayStation Care - Gestión de Dispositivos");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
