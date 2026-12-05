package cl.duoc.playstation.controller;

import cl.duoc.playstation.model.Cliente;
import cl.duoc.playstation.repository.ClienteRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class ListaClienteController {

    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TextField txtNombreEditar;
    @FXML private Label lblMensaje;

    private final ClienteRepository clienteRepository = new ClienteRepository();
    private final ObservableList<Cliente> listaObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        cargarDatos();

        // Detectar la selección en la TableView y colocar el nombre en el TextField
        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNombreEditar.setText(newSelection.getNombre());
            } else {
                txtNombreEditar.clear();
            }
        });
    }

    public void cargarDatos() {
        listaObservable.setAll(clienteRepository.obtenerTodos());
        tablaClientes.setItems(listaObservable);
    }

    @FXML
    private void handleModificar() {
        Cliente clienteSeleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado == null) {
            mostrarMensaje("Selecciona un jugador de la tabla para modificar.", true);
            return;
        }

        try {
            String nuevoNombre = txtNombreEditar.getText();
            clienteRepository.actualizar(clienteSeleccionado.getId(), nuevoNombre);
            cargarDatos();
            mostrarMensaje("Jugador actualizado con éxito en PlayStation Care.", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (Exception e) {
            mostrarMensaje("Error al actualizar en la base de datos.", true);
        }
    }

    @FXML
    private void handleEliminar() {
        Cliente clienteSeleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado == null) {
            mostrarMensaje("Selecciona un jugador de la tabla para eliminar.", true);
            return;
        }

        // Confirmación antes de borrar
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar eliminación");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de eliminar al jugador '" + clienteSeleccionado.getNombre() + "'?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                clienteRepository.eliminar(clienteSeleccionado.getId());
                cargarDatos();
                txtNombreEditar.clear();
                mostrarMensaje("Jugador eliminado con éxito de PlayStation Care.", false);
            } catch (Exception e) {
                mostrarMensaje("Error al eliminar en la base de datos.", true);
            }
        }
    }

    private void mostrarMensaje(String texto, boolean esError) {
        if (lblMensaje != null) {
            // Azul eléctrico PlayStation (#0070D1) para éxito y Rojo (#DC2626) para error
            lblMensaje.setStyle(esError
                    ? "-fx-text-fill: #DC2626; -fx-font-weight: bold;"
                    : "-fx-text-fill: #0070D1; -fx-font-weight: bold;");
            lblMensaje.setText(texto);
        }
    }

    @FXML
    private void handleAbrirNuevoCliente(ActionEvent event) {
        try {
            // Ajusta esta ruta al nombre exacto de tu vista de registro (ej: ventana1.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/playstation/view/ventana1.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("PlayStation Care - Registrar Nuevo Jugador");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSalir() {
        System.exit(0);
    }
}
