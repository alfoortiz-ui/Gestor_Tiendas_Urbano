package org.gestortiendasurbano.controller;

import org.gestortiendasurbano.dao.PersistenciaException;
import org.gestortiendasurbano.model.Producto;
import org.gestortiendasurbano.model.PrendaSuperior;
import org.gestortiendasurbano.model.PrendaExterior;
import org.gestortiendasurbano.model.PrendaInferior;
import org.gestortiendasurbano.model.Proveedor;
import org.gestortiendasurbano.model.Calculable;
import org.gestortiendasurbano.database.DatabaseConnection;
import org.gestortiendasurbano.dao.ProductoDao;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;



import java.sql.SQLException;
public class ProductoController {
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colSku;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, String> colTipo;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Double> colPrecioVenta;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String> colEstado;

    @FXML private ComboBox<String> cmbTipoPrenda;
    @FXML private TextField txtId;
    @FXML private TextField txtSku;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtTallaSuperior;
    @FXML private TextField txtTipoCuello;
    @FXML private TextField txtTipoManga;

    @FXML private TextField txtTallaExterior;
    @FXML private TextField txtMaterialExterior;
    @FXML private TextField txtNivelAbrigo;

    @FXML private TextField txtTallaInferior;
    @FXML private TextField txtTipoPrenda;
    @FXML private TextField txtTipoCorte;

    @FXML private Label lblEstado;

    private final ProductoDao productoDao = new ProductoDao();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();


    @FXML
    public void initialize() {
        cmbTipoPrenda.getItems().addAll("Superior", "Exterior", "Inferior");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSku.setCellValueFactory(new PropertyValueFactory<>("sku"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecioVenta.setCellValueFactory(new PropertyValueFactory<>("precioVenta"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(cellData -> {
            Producto prod = cellData.getValue();
            String tipo = "";
            if (prod instanceof PrendaSuperior) {
                tipo = "Superior";
            } else if (prod instanceof PrendaExterior) {
                tipo = "Exterior";

            } else if (prod instanceof PrendaInferior) {
                tipo = "Inferior";
            }
            return new SimpleStringProperty(tipo);
        });

        tablaProductos.setItems(getProductos());
        cargarProductos();
    }

    public ObservableList<Producto> getProductos() {return listaProductos;}


    public void cargarProductos() {
        try {
            listaProductos.setAll(productoDao.listarTodos());
            lblEstado.setText("Productos cargados" + getProductos().size());

        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. revisar conexion a mySQl", e);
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
    @FXML
    private void  seleccionarProducto() {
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
        txtSku.setText(seleccionado.getSku());
        txtNombre.setText(seleccionado.getNombre());
        txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
        txtStock.setText(String.valueOf(seleccionado.getStock()));

        if  (seleccionado instanceof PrendaSuperior) {
            cmbTipoPrenda.setValue("Superior");
            txtTallaSuperior.setText(String.valueOf(((PrendaSuperior) seleccionado).getTalla()));
            txtTipoCuello.setText(String.valueOf(((PrendaSuperior) seleccionado).getTipoCuello()));
            txtTipoManga.setText(String.valueOf(((PrendaSuperior) seleccionado).getTipoManga()));
        }
        else if (seleccionado instanceof PrendaExterior) {
            cmbTipoPrenda.setValue("Exterior");
            txtTallaExterior.setText(String.valueOf(((PrendaExterior) seleccionado).getTalla()));
            txtMaterialExterior.setText(String.valueOf(((PrendaExterior) seleccionado).getMaterialExterior()));
        } else if (seleccionado instanceof PrendaInferior) {
            cmbTipoPrenda.setValue("Inferior");
            txtTallaInferior.setText(String.valueOf(((PrendaInferior) seleccionado).getTalla()));
            txtTipoPrenda.setText(((PrendaInferior) seleccionado).getTipoPrenda());
            txtTipoCorte.setText(((PrendaInferior) seleccionado).getTipoCorte());
        }


    }
    @FXML
    private void eliminarProducto() {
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
        confirmacion.showAndWait()
                .filter(respuesta -> respuesta == ButtonType.OK)
                .ifPresent(respuesta -> productoDao.eliminar(seleccionado.getId()));
        cargarProductos();
    }

        @FXML
        private void guardarProducto() throws SQLException {
        String sku = txtSku.getText();
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stock = Integer.parseInt(txtStock.getText());

        if (cmbTipoPrenda.getValue().equals("Superior")) {
            String talla = txtTallaSuperior.getText();
            String cuello = txtTipoCuello.getText();
            String manga = txtTipoManga.getText();
            PrendaSuperior s = new PrendaSuperior(0, sku, nombre, precio, stock, talla, cuello, manga);
            productoDao.insertar(s);
        } else if (cmbTipoPrenda.getValue().equals("Exterior")) {
            String talla = txtTallaExterior.getText();
            String material = txtMaterialExterior.getText();
            String abrigo = txtNivelAbrigo.getText();
            PrendaExterior e = new PrendaExterior(0, sku, nombre, precio, stock, talla, material, abrigo);
            productoDao.insertar(e);
        } else {
            int talla = Integer.parseInt(txtTallaInferior.getText());
            String tipoPrenda = txtTipoPrenda.getText();
            String corte = txtTipoCorte.getText();
            PrendaInferior i = new PrendaInferior(0, sku, nombre, precio, stock, talla, tipoPrenda, corte);
            productoDao.insertar(i);
        }
        cargarProductos();
    }

    @FXML
    private void actualizarProducto() throws SQLException {
        int id = Integer.parseInt(txtId.getText());
        String sku = txtSku.getText();
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stock = Integer.parseInt(txtStock.getText());

        if (cmbTipoPrenda.getValue().equals("Superior")) {
            String talla = txtTallaSuperior.getText();
            String cuello = txtTipoCuello.getText();
            String manga = txtTipoManga.getText();
            PrendaSuperior s = new PrendaSuperior(id, sku, nombre, precio, stock, talla, cuello, manga);
            productoDao.actualizar(s);
        } else if (cmbTipoPrenda.getValue().equals("Exterior")) {
            String talla = txtTallaExterior.getText();
            String material = txtMaterialExterior.getText();
            String abrigo = txtNivelAbrigo.getText();
            PrendaExterior e = new PrendaExterior(id, sku, nombre, precio, stock, talla, material, abrigo);
            productoDao.actualizar(e);
        } else {
            int talla = Integer.parseInt(txtTallaInferior.getText());
            String tipoPrenda = txtTipoPrenda.getText();
            String corte = txtTipoCorte.getText();
            PrendaInferior i = new PrendaInferior(id, sku, nombre, precio, stock, talla, tipoPrenda, corte);
            productoDao.actualizar(i);
        }
        cargarProductos();
    }

    @FXML
    private void limpiar() {
        txtId.clear();
        txtSku.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtTallaSuperior.clear();
        txtTipoCuello.clear();
        txtTipoManga.clear();
        txtTallaExterior.clear();
        txtMaterialExterior.clear();
        txtNivelAbrigo.clear();
        txtTallaInferior.clear();
        txtTipoPrenda.clear();
        txtTipoCorte.clear();
        cmbTipoPrenda.setValue(null);
        tablaProductos.getSelectionModel().clearSelection();
    }
}