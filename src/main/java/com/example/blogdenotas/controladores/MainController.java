package com.example.blogdenotas.controladores;

import com.example.blogdenotas.negocio.Nota;
import com.example.blogdenotas.negocio.NotaService;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.util.List;
import java.util.Optional;

public class MainController {

    @FXML private TableView<Nota> tablaNotas;
    @FXML private TableColumn<Nota, String> colTitulo;
    @FXML private TableColumn<Nota, String> colFecha;

    @FXML private TextField txtTitulo;
    @FXML private TextArea txtContenido;
    @FXML private TextField txtBuscar;
    @FXML private Button btnAgregar;
    @FXML private Button btnGuardarCambios;
    @FXML private Button btnEliminar;

    private final NotaService servicio = new NotaService();
    private Nota seleccionada = null;

    @FXML
    public void initialize() {
        colTitulo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTitulo()));
        colFecha.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFechaString()));

        // cargar datos iniciales
        actualizarTabla(servicio.listarNotas());

        // listener búsqueda (filtrado en tiempo real)
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            List<Nota> filtradas = servicio.buscarNotas(newVal);
            actualizarTabla(filtradas);
        });

        // evento doble click para cargar en formulario
        tablaNotas.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                seleccionarNota();
            }
        });
    }

    private void actualizarTabla(List<Nota> lista) {
        tablaNotas.getItems().setAll(lista);
    }

    @FXML
    private void onAgregar() {
        String titulo = txtTitulo.getText().trim();
        String contenido = txtContenido.getText().trim();
        if (titulo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El título no puede estar vacío.");
            return;
        }
        servicio.agregarNota(titulo, contenido);
        limpiarFormulario();
        actualizarTabla(servicio.listarNotas());
    }

    @FXML
    private void onSeleccionar() {
        seleccionarNota();
    }

    private void seleccionarNota() {
        seleccionada = tablaNotas.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            txtTitulo.setText(seleccionada.getTitulo());
            txtContenido.setText(seleccionada.getContenido());
        }
    }

    @FXML
    private void onGuardarCambios() {
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Información", "Seleccione primero una nota para editar.");
            return;
        }
        String titulo = txtTitulo.getText().trim();
        String contenido = txtContenido.getText().trim();
        if (titulo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El título no puede estar vacío.");
            return;
        }
        servicio.actualizarNota(seleccionada.getId(), titulo, contenido);
        actualizarTabla(servicio.listarNotas());
        limpiarFormulario();
        seleccionada = null;
    }

    @FXML
    private void onEliminar() {
        Nota n = tablaNotas.getSelectionModel().getSelectedItem();
        if (n == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Información", "Seleccione una nota a eliminar.");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText("¿Desea eliminar la nota seleccionada?");
        confirm.setContentText(n.getTitulo());
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            servicio.eliminarNota(n.getId());
            actualizarTabla(servicio.listarNotas());
            limpiarFormulario();
            seleccionada = null;
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarFormulario();
        seleccionada = null;
    }

    private void limpiarFormulario() {
        txtTitulo.clear();
        txtContenido.clear();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
