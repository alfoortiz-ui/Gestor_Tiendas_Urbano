package org.gestortiendasurbano.controller;
import org.gestortiendasurbano.dao.PersistenciaException;
import org.gestortiendasurbano.dao.ProductoDao;
import org.gestortiendasurbano.model.Proveedor;
import org.gestortiendasurbano.model.Producto;
import org.gestortiendasurbano.model.PrendaInferior;
import org.gestortiendasurbano.model.PrendaExterior;
import org.gestortiendasurbano.model.PrendaSuperior;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.SQLException;

public class ProductoController {
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String> colTipo;

    @FXML private ComboBox cmbTipo;
    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtGarantia;
    @FXML private TextField txtTalla;
    @FXML private TextField txtMaterial;

    @FXML private Label lblEstado;

    private final ProductoDao productoDao = new ProductoDao();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {


        cmbTipo.getItems().addAll("Electrodomestico","Vestuario");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colTipo.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            String tipo="";
            if (prod instanceof Electrodomestico) {
                tipo = "Electrodomestico";
            } else if (prod instanceof Vestuario) {
                tipo = "Vestuario";
            }
            return new SimpleStringProperty(tipo);
        });

        tablaProductos.setItems(getProductos());
        cargarProductos();

    }

    public ObservableList<Producto> getProductos() {
        return listaProductos;
    }

    public void cargarProductos()  {
        try {
            listaProductos.setAll(productoDao.listarTodos());
            lblEstado.setText("Productos cargados: " + getProductos().size());
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.", e);
        }
    }

    // Se deja un ejemplo simple de ingreso de 2 productos
    @FXML
    private void guardarProducto() throws SQLException {
        String nombre=txtNombre.getText();
        double precio= Double.parseDouble(txtPrecio.getText());
        int stock= Integer.parseInt(txtStock.getText());
        int garantia= Integer.parseInt(txtGarantia.getText());
        String talla=txtTalla.getText();
        String material=txtMaterial.getText();
        if (cmbTipo.getValue().equals("Electrodomestico")) {
            Electrodomestico e = new Electrodomestico(0, nombre,precio,stock,garantia);
            productoDao.insertar(e);
        }
        else {
            Vestuario v = new Vestuario(0, nombre,precio,stock,talla,material);
            productoDao.insertar(v);
        }
        cargarProductos();
    }


    @FXML
    private void actualizarProducto() throws SQLException {
        int id= Integer.parseInt(txtId.getText());
        String nombre=txtNombre.getText();
        double precio= Double.parseDouble(txtPrecio.getText());
        int stock= Integer.parseInt(txtStock.getText());
        int garantia= Integer.parseInt(txtGarantia.getText());
        String talla=txtTalla.getText();
        String material=txtMaterial.getText();
        if (cmbTipo.getValue().equals("Electrodomestico")) {
            Electrodomestico e = new Electrodomestico(id, nombre,precio,stock,garantia);
            productoDao.actualizar(e);
        }
        else {
            Vestuario v = new Vestuario(id, nombre,precio,stock,talla,material);
            productoDao.actualizar(v);
        }
        cargarProductos();
    }

    @FXML
    private void eliminarProducto(){
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == javafx.scene.control.ButtonType.OK)
                .ifPresent(respuesta -> productoDao.eliminar(seleccionado.getId()));
        cargarProductos();

    }

    @FXML
    private void  seleccionarProducto(){
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        txtId.setText(String.valueOf(seleccionado.getId()));
        txtNombre.setText(seleccionado.getNombre());
        txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
        txtStock.setText(String.valueOf((seleccionado.getStock())));
        if (seleccionado instanceof Electrodomestico) {
            cmbTipo.setValue("Electrodomestico");
            txtGarantia.setText(String.valueOf(((Electrodomestico) seleccionado).getGarantia()));
        }
        else{
            cmbTipo.setValue("Vestuario");
            txtTalla.setText(((Vestuario) seleccionado).getTalla());
            txtMaterial.setText(((Vestuario) seleccionado).getTalla());
        }
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblEstado.setText("Se produjo un error. Revisa la conexión.");
        e.printStackTrace();
    }
}
