package org.gestortiendasurbano.controller;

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
    @FXML private TableColumn<Producto, Integer> colSku;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colTipo;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Double> colPrecioVenta;
    @FXML private TableColumn<Producto, Double> colStock;
    @FXML private TableColumn<Producto, Double> colEstado;

    @FXML private ComboBox cmbTipoPrenda;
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
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecioVenta.setCellValueFactory(new PropertyValueFactory<>("precioVenta"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
    }

}
