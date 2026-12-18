package org.gestortiendasurbano.dao;

import org.gestortiendasurbano.database.DatabaseConnection;
import org.gestortiendasurbano.model.PrendaExterior;
import org.gestortiendasurbano.model.PrendaInferior;
import org.gestortiendasurbano.model.PrendaSuperior;
import org.gestortiendasurbano.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDao {

    public List<Producto> listarTodos() throws PersistenciaException {
        List<Producto> listaProductos = new ArrayList<>();
        String sql = "SELECT * FROM producto ORDER BY id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("id_tipo");

                if (tipo == 1) {
                    PrendaSuperior prenda = new PrendaSuperior(
                            rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_adquisicion"),
                            rs.getInt("stock"),
                            rs.getString("talla"),
                            rs.getString("tipo_cuello"),
                            rs.getString("tipo_manga")
                    );
                    listaProductos.add(prenda);
                } else if (tipo == 2) {
                    PrendaExterior prenda = new PrendaExterior(
                            rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_adquisicion"),
                            rs.getInt("stock"),
                            rs.getString("talla"),
                            rs.getString("material_exterior"),
                            rs.getString("nivel_abrigo")
                    );
                    listaProductos.add(prenda);
                } else if (tipo == 3) {
                    PrendaInferior prenda = new PrendaInferior(
                            rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("costo_adquisicion"),
                            rs.getInt("stock"),
                            rs.getInt("talla"),
                            rs.getString("tipo_prenda"),
                            rs.getString("tipo_corte")
                    );
                    listaProductos.add(prenda);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los productos desde la base de datos", e);
        }
        return listaProductos;
    }

    public void insertar(Producto producto) throws SQLException {
        if (producto instanceof PrendaSuperior) {
            PrendaSuperior sup = (PrendaSuperior) producto;
            String sql = "INSERT INTO producto(sku, nombre, costo_adquisicion, stock, talla, tipo_cuello, tipo_manga, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sup.getSku());
            ps.setString(2, sup.getNombre());
            ps.setDouble(3, sup.getPrecio());
            ps.setInt(4, sup.getStock());
            ps.setString(5, sup.getTalla());
            ps.setString(6, sup.getTipoCuello());
            ps.setString(7, sup.getTipoManga());
            ps.setInt(8, 1);
            ps.executeUpdate();
        } else if (producto instanceof PrendaExterior) {
            PrendaExterior ext = (PrendaExterior) producto;
            String sql = "INSERT INTO producto(sku, nombre, costo_adquisicion, stock, talla, material_exterior, nivel_abrigo, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ext.getSku());
            ps.setString(2, ext.getNombre());
            ps.setDouble(3, ext.getPrecio());
            ps.setInt(4, ext.getStock());
            ps.setString(5, ext.getTalla());
            ps.setString(6, ext.getMaterialExterior());
            ps.setString(7, ext.getNivelAbrigo());
            ps.setInt(8, 2);
            ps.executeUpdate();
        } else if (producto instanceof PrendaInferior) {
            PrendaInferior inf = (PrendaInferior) producto;
            String sql = "INSERT INTO producto(sku, nombre, costo_adquisicion, stock, talla, tipo_prenda, tipo_corte, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, inf.getSku());
            ps.setString(2, inf.getNombre());
            ps.setDouble(3, inf.getPrecio());
            ps.setInt(4, inf.getStock());
            ps.setInt(5, inf.getTalla());
            ps.setString(6, inf.getTipoPrenda());
            ps.setString(7, inf.getTipoCorte());
            ps.setInt(8, 3);
            ps.executeUpdate();
        }
    }

    public void actualizar(Producto producto) throws SQLException {
        if (producto instanceof PrendaSuperior) {
            PrendaSuperior sup = (PrendaSuperior) producto;
            String sql = "UPDATE producto SET sku=?, nombre=?, costo_adquisicion=?, stock=?, talla=?, tipo_cuello=?, tipo_manga=?, material_exterior=NULL, nivel_abrigo=NULL, tipo_prenda=NULL, tipo_corte=NULL, id_tipo=1 WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sup.getSku());
            ps.setString(2, sup.getNombre());
            ps.setDouble(3, sup.getPrecio());
            ps.setInt(4, sup.getStock());
            ps.setString(5, sup.getTalla());
            ps.setString(6, sup.getTipoCuello());
            ps.setString(7, sup.getTipoManga());
            ps.setInt(8, sup.getId());
            ps.executeUpdate();
        } else if (producto instanceof PrendaExterior) {
            PrendaExterior ext = (PrendaExterior) producto;
            String sql = "UPDATE producto SET sku=?, nombre=?, costo_adquisicion=?, stock=?, talla=?, material_exterior=?, nivel_abrigo=?, tipo_cuello=NULL, tipo_manga=NULL, tipo_prenda=NULL, tipo_corte=NULL, id_tipo=2 WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, ext.getSku());
            ps.setString(2, ext.getNombre());
            ps.setDouble(3, ext.getPrecio());
            ps.setInt(4, ext.getStock());
            ps.setString(5, ext.getTalla());
            ps.setString(6, ext.getMaterialExterior());
            ps.setString(7, ext.getNivelAbrigo());
            ps.setInt(8, ext.getId());
            ps.executeUpdate();
        } else if (producto instanceof PrendaInferior) {
            PrendaInferior inf = (PrendaInferior) producto;
            String sql = "UPDATE producto SET sku=?, nombre=?, costo_adquisicion=?, stock=?, talla=?, tipo_prenda=?, tipo_corte=?, tipo_cuello=NULL, tipo_manga=NULL, material_exterior=NULL, nivel_abrigo=NULL, id_tipo=3 WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, inf.getSku());
            ps.setString(2, inf.getNombre());
            ps.setDouble(3, inf.getPrecio());
            ps.setInt(4, inf.getStock());
            ps.setInt(5, inf.getTalla());
            ps.setString(6, inf.getTipoPrenda());
            ps.setString(7, inf.getTipoCorte());
            ps.setInt(8, inf.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idd) {
        String sql = "DELETE FROM producto WHERE id=?";
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

