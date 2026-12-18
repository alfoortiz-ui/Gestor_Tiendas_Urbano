package org.gestortiendasurbano.controller;

import org.gestortiendasurbano.dao.PersistenciaException;
import org.gestortiendasurbano.model.Producto;
import org.gestortiendasurbano.model.PrendaSuperior;
import org.gestortiendasurbano.model.PrendaExterior;
import org.gestortiendasurbano.model.PrendaInferior;
import org.gestortiendasurbano.dao.ProductoDao;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.Locale;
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
    @FXML private TextField txtBuscar;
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
    @FXML private TitledPane paneSuperior;
    @FXML private TitledPane paneExterior;
    @FXML private TitledPane paneInferior;

    private final ProductoDao productoDao = new ProductoDao();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();


    @FXML
    public void initialize() {
        cmbTipoPrenda.getItems().addAll("Superior", "Exterior", "Inferior");
        cmbTipoPrenda.setOnAction(event -> actualizarPanelesTipo());
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSku.setCellValueFactory(new PropertyValueFactory<>("sku"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecioVenta.setCellValueFactory(cellData -> new javafx.beans.property.SimpleDoubleProperty(
                cellData.getValue().calcularPrecioVenta()).asObject());
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getStock() == 0 ? "Agotado" :
                        cellData.getValue().getStock() <= 5 ? "Bajo stock" : "Disponible"));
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

        FilteredList<Producto> productosFiltrados = new FilteredList<>(listaProductos, producto -> true);

        txtBuscar.textProperty().addListener((observable, textoAnterior, textoNuevo) -> {
            productosFiltrados.setPredicate(producto -> {
                if (textoNuevo == null || textoNuevo.trim().isEmpty()) {
                    return true;
                }

                String filtro = textoNuevo.trim().toLowerCase(Locale.ROOT);
                String sku = producto.getSku() == null ? "" : producto.getSku().toLowerCase(Locale.ROOT);
                String nombre = producto.getNombre() == null ? "" : producto.getNombre().toLowerCase(Locale.ROOT);
                String tipo = producto.getTipo() == null ? "" : producto.getTipo().toLowerCase(Locale.ROOT);

                return sku.contains(filtro) || nombre.contains(filtro) || tipo.contains(filtro);
            });
        });

        SortedList<Producto> productosOrdenados = new SortedList<>(productosFiltrados);
        productosOrdenados.comparatorProperty().bind(tablaProductos.comparatorProperty());
        tablaProductos.setItems(productosOrdenados);
        actualizarPanelesTipo();
        cargarProductos();
    }

    public ObservableList<Producto> getProductos() {return listaProductos;}


    public void cargarProductos() {
        try {
            listaProductos.setAll(productoDao.listarTodos());
            lblEstado.setText("Productos cargados: " + getProductos().size());

        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los productos. revisar conexion a mySQl", e);
        }
    }





    private void mostrarError(String mensaje, Exception e) {
        lblEstado.setText(mensaje + " " + (e.getMessage() == null ? "" : e.getMessage()));
        lblEstado.getStyleClass().remove("status-success");
        if (!lblEstado.getStyleClass().contains("status-error")) lblEstado.getStyleClass().add("status-error");
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage() == null ? "Ocurrió un error inesperado." : e.getMessage());
        alert.showAndWait();
        lblEstado.requestLayout();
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
        txtSku.setEditable(false);
        cmbTipoPrenda.setDisable(true);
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
        private void guardarProducto() {
        try {
        String sku = txtSku.getText().trim();
        String nombre = txtNombre.getText().trim();
        if (sku.isEmpty() || nombre.isEmpty())
            throw new IllegalArgumentException("Ingresa el SKU y el nombre.");
        if (cmbTipoPrenda.getValue() == null)
            throw new IllegalArgumentException("Selecciona el tipo de prenda.");
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        int stock = Integer.parseInt(txtStock.getText().trim());
        if (precio <= 0)
            throw new IllegalArgumentException("El costo de adquisición debe ser mayor que cero.");
        if (stock < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo.");

        if (cmbTipoPrenda.getValue().equals("Superior")) {
            String talla = txtTallaSuperior.getText();
            String cuello = txtTipoCuello.getText();
            String manga = txtTipoManga.getText();
            validarAtributos(talla, cuello, manga);
            PrendaSuperior s = new PrendaSuperior(0, sku, nombre, precio, stock, talla, cuello, manga);
            productoDao.insertar(s);
        } else if (cmbTipoPrenda.getValue().equals("Exterior")) {
            String talla = txtTallaExterior.getText();
            String material = txtMaterialExterior.getText();
            String abrigo = txtNivelAbrigo.getText();
            validarAtributos(talla, material, abrigo);
            PrendaExterior e = new PrendaExterior(0, sku, nombre, precio, stock, talla, material, abrigo);
            productoDao.insertar(e);
        } else {
            int talla = Integer.parseInt(txtTallaInferior.getText());
            if (talla <= 0) throw new IllegalArgumentException("La talla inferior debe ser un número mayor que cero.");
            String tipoPrenda = txtTipoPrenda.getText();
            String corte = txtTipoCorte.getText();
            validarAtributos(tipoPrenda, corte);
            PrendaInferior i = new PrendaInferior(0, sku, nombre, precio, stock, talla, tipoPrenda, corte);
            productoDao.insertar(i);
        }
        cargarProductos();
        mostrarExito("Producto guardado correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            mostrarError("No se pudo guardar el producto. Revisa los datos ingresados.", e);
        }
    }

    @FXML
    private void actualizarProducto() {
        try {
        // SI NO ESTÁ SELECCIONADO
        if (tablaProductos.getSelectionModel().getSelectedItem() == null)
            throw new IllegalArgumentException("Selecciona un producto antes de actualizar.");
        if (cmbTipoPrenda.getValue() == null)
            throw new IllegalArgumentException("Selecciona el tipo de prenda.");

        int id = Integer.parseInt(txtId.getText());
        String sku = txtSku.getText();
        String nombre = txtNombre.getText();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stock = Integer.parseInt(txtStock.getText());

        if (nombre.trim().isEmpty())
            throw new IllegalArgumentException("Ingresa el nombre del producto.");
        if (precio <= 0)
            throw new IllegalArgumentException("El costo de adquisición debe ser mayor que cero.");
        if (stock < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo.");

        if (cmbTipoPrenda.getValue().equals("Superior")) {
            String talla = txtTallaSuperior.getText();
            String cuello = txtTipoCuello.getText();
            String manga = txtTipoManga.getText();
            validarAtributos(talla, cuello, manga);
            PrendaSuperior s = new PrendaSuperior(id, sku, nombre, precio, stock, talla, cuello, manga);
            productoDao.actualizar(s);
        } else if (cmbTipoPrenda.getValue().equals("Exterior")) {
            String talla = txtTallaExterior.getText();
            String material = txtMaterialExterior.getText();
            String abrigo = txtNivelAbrigo.getText();
            validarAtributos(talla, material, abrigo);
            PrendaExterior e = new PrendaExterior(id, sku, nombre, precio, stock, talla, material, abrigo);
            productoDao.actualizar(e);
        } else {
            int talla = Integer.parseInt(txtTallaInferior.getText());
            if (talla <= 0) throw new IllegalArgumentException("La talla inferior debe ser un número mayor que cero.");
            String tipoPrenda = txtTipoPrenda.getText();
            String corte = txtTipoCorte.getText();
            validarAtributos(tipoPrenda, corte);
            PrendaInferior i = new PrendaInferior(id, sku, nombre, precio, stock, talla, tipoPrenda, corte);
            productoDao.actualizar(i);
        }
        cargarProductos();
        mostrarExito("Producto actualizado correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            mostrarError("No se pudo actualizar el producto. Revisa los datos ingresados.", e);
        }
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
        txtSku.setEditable(true);
        cmbTipoPrenda.setDisable(false);
        actualizarPanelesTipo();
    }

    private void actualizarPanelesTipo() {
        String tipo = cmbTipoPrenda.getValue();
        paneSuperior.setDisable(!"Superior".equals(tipo));
        paneExterior.setDisable(!"Exterior".equals(tipo));
        paneInferior.setDisable(!"Inferior".equals(tipo));
        paneSuperior.setExpanded("Superior".equals(tipo));
        paneExterior.setExpanded("Exterior".equals(tipo));
        paneInferior.setExpanded("Inferior".equals(tipo));
    }

    private void validarAtributos(String... valores) {
        for (String valor : valores) {
            if (valor == null || valor.trim().isEmpty()) {
                throw new IllegalArgumentException("Completa todos los atributos de la prenda seleccionada.");
            }
        }
    }

    private void mostrarExito(String mensaje) {
        lblEstado.setText(mensaje);
        lblEstado.getStyleClass().remove("status-error");
        if (!lblEstado.getStyleClass().contains("status-success")) lblEstado.getStyleClass().add("status-success");
    }
}
