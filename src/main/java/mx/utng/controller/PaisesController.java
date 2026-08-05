package mx.utng.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import mx.utng.dao.PaisesDAO;
import mx.utng.Pais;

public class PaisesController {

    @FXML
    private TextField txtPais;
    @FXML
    private TextField txtCapital;
    @FXML
    private TextField txtPoblacion;
    @FXML
    private TextField txtMoneda;
    @FXML
    private TextField txtBuscar;

    @FXML
    private TableView<Pais> tblPaises;
    @FXML
    private TableColumn<Pais, Integer> colId;
    @FXML
    private TableColumn<Pais, String> colPais;
    @FXML
    private TableColumn<Pais, String> colCapital;
    @FXML
    private TableColumn<Pais, Integer> colPoblacion;
    @FXML
    private TableColumn<Pais, String> colMoneda;

    private PaisesDAO dao = new PaisesDAO();

    @FXML
    private void nuevo() {
        limpiar();
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idPais"));
        colPais.setCellValueFactory(new PropertyValueFactory<>("pais"));
        colCapital.setCellValueFactory(new PropertyValueFactory<>("capital"));
        colPoblacion.setCellValueFactory(new PropertyValueFactory<>("poblacion"));
        colMoneda.setCellValueFactory(new PropertyValueFactory<>("moneda"));

        cargarPaises();
    }

    private void cargarPaises() {
        ObservableList<Pais> lista = FXCollections.observableArrayList(dao.listar());
        tblPaises.setItems(lista);
    }

    @FXML
    private void guardarPais() {
        Pais paisObj = new Pais();
        paisObj.setPais(txtPais.getText());
        paisObj.setCapital(txtCapital.getText());
        paisObj.setPoblacion(Integer.parseInt(txtPoblacion.getText()));
        paisObj.setMoneda(txtMoneda.getText());

        if (dao.insertar(paisObj)) {
            mostrarMensaje("País guardado correctamente");
            limpiar();
            cargarPaises();
        } else {
            mostrarMensaje("Error al guardar el país");
        }
    }

    @FXML
    private void actualizar() {
        Pais paisObj = new Pais();
        paisObj.setPais(txtPais.getText());
        paisObj.setCapital(txtCapital.getText());
        paisObj.setPoblacion(Integer.parseInt(txtPoblacion.getText()));
        paisObj.setMoneda(txtMoneda.getText());
        paisObj.setIdPais(Integer.parseInt(txtBuscar.getText()));

        if (dao.actualizar(paisObj)) {
            mostrarMensaje("País actualizado correctamente");
            limpiar();
            cargarPaises();
        } else {
            mostrarMensaje("Error al actualizar el país");
        }
    }

    @FXML
    private void eliminar() {
        int id = Integer.parseInt(txtBuscar.getText());

        if (dao.eliminar(id)) {
            mostrarMensaje("País eliminado");
            limpiar();
            cargarPaises();
            txtBuscar.clear();
        } else {
            mostrarMensaje("País no encontrado");
        }
    }

    @FXML
    private void limpiar() {
        txtPais.clear();
        txtCapital.clear();
        txtPoblacion.clear();
        txtMoneda.clear();
        txtPais.requestFocus();
    }

    @FXML
    private void buscar() {
        Pais paisObj = dao.buscar(Integer.parseInt(txtBuscar.getText()));

        if (paisObj != null) {
            txtPais.setText(paisObj.getPais());
            txtCapital.setText(paisObj.getCapital());
            txtPoblacion.setText("" + paisObj.getPoblacion());
            txtMoneda.setText(paisObj.getMoneda());
        } else {
            mostrarMensaje("País no encontrado");
        }
    }

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Sistema de Gestión de Países");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}