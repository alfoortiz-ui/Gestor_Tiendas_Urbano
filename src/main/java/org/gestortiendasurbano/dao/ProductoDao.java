package org.gestortiendasurbano.dao;

import org.gestortiendasurbano.database.DatabaseConnection;
import org.gestortiendasurbano.model.PrendaExterior;
import org.gestortiendasurbano.model.PrendaInferior;
import org.gestortiendasurbano.model.Producto;
import org.gestortiendasurbano.model.PrendaSuperior;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
                tipo= rs.getInt("id_tipo");
                if (tipo == 1) {
                    PrendaSuperior prenda = new PrendaSuperior(rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getString("talla"),
                            rs.getString("tipo_cuello"),
                            rs.getString("tipo_manga"));
                    listaProductos.add(prenda);
                }
                else if (tipo == 2) {
                    PrendaExterior prenda = new PrendaExterior(rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getString("talla"),
                            rs.getString("material_exterior"),
                            rs.getString("nivel_abrigo"));
                    listaProductos.add(prenda);
                }
                else if (tipo == 3) {
                    PrendaInferior prenda = new PrendaInferior(rs.getInt("id"),
                            rs.getString("sku"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getInt("talla"),
                            rs.getString("tipo_prenda"),
                            rs.getString("tipo_corte"));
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
            PrendaSuperior prenda=(PrendaSuperior) producto;
            String sql = "INSERT INTO producto(sku, nombre, precio, stock, talla, tipo_cuello, tipo_manga, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getSku());
            ps.setString(2, prenda.getNombre());
            ps.setDouble(3, prenda.getPrecio());
            ps.setInt(4, prenda.getStock());
            ps.setString(5, prenda.getTalla());
            ps.setString(6, prenda.getTipoCuello());
            ps.setString(7, prenda.getTipoManga());
            ps.setInt(8, 1);
            ps.executeUpdate();
        }
        else if (producto instanceof PrendaExterior) {
            PrendaExterior prenda=(PrendaExterior) producto;
            String sql = "INSERT INTO producto(sku, nombre, precio, stock, talla, material_exterior, nivel_abrigo, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getSku());
            ps.setString(2, prenda.getNombre());
            ps.setDouble(3, prenda.getPrecio());
            ps.setInt(4, prenda.getStock());
            ps.setString(5, prenda.getTalla());
            ps.setString(6, prenda.getMaterialExterior());
            ps.setString(7, prenda.getNivelAbrigo());
            ps.setInt(8, 2);
            ps.executeUpdate();
        }
        else if (producto instanceof PrendaInferior) {
            PrendaInferior prenda=(PrendaInferior) producto;
            String sql = "INSERT INTO producto(sku, nombre, precio, stock, talla, tipo_prenda, tipo_corte, id_tipo) VALUES (?,?,?,?,?,?,?,?)";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getSku());
            ps.setString(2, prenda.getNombre());
            ps.setDouble(3, prenda.getPrecio());
            ps.setInt(4, prenda.getStock());
            ps.setInt(5, prenda.getTalla());
            ps.setString(6, prenda.getTipoPrenda());
            ps.setString(7, prenda.getTipoCorte());
            ps.setInt(8, 3);
            ps.executeUpdate();
        }
    }

    public void actualizar(Producto producto) throws SQLException {
        if (producto instanceof PrendaSuperior) {
            PrendaSuperior prenda=(PrendaSuperior) producto;
            String sql = "UPDATE producto SET nombre=?, precio=?, stock=?, talla=?, tipo_cuello=?, tipo_manga=?, material_exterior=null, nivel_abrigo=null, tipo_prenda=null, tipo_corte=null, id_tipo=? WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getNombre());
            ps.setDouble(2, prenda.getPrecio());
            ps.setInt(3, prenda.getStock());
            ps.setString(4, prenda.getTalla());
            ps.setString(5, prenda.getTipoCuello());
            ps.setString(6, prenda.getTipoManga());
            ps.setInt(7, 1);
            ps.setInt(8, prenda.getId());
            ps.executeUpdate();
        }
        else if (producto instanceof PrendaExterior) {
            PrendaExterior prenda=(PrendaExterior) producto;
            String sql = "UPDATE producto SET nombre=?, precio=?, stock=?, talla=?, material_exterior=?, nivel_abrigo=?, tipo_cuello=null, tipo_manga=null, tipo_prenda=null, tipo_corte=null, id_tipo=? WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getNombre());
            ps.setDouble(2, prenda.getPrecio());
            ps.setInt(3, prenda.getStock());
            ps.setString(4, prenda.getTalla());
            ps.setString(5, prenda.getMaterialExterior());
            ps.setString(6, prenda.getNivelAbrigo());
            ps.setInt(7, 2);
            ps.setInt(8, prenda.getId());
            ps.executeUpdate();
        }
        else if (producto instanceof PrendaInferior) {
            PrendaInferior prenda=(PrendaInferior) producto;
            String sql = "UPDATE producto SET nombre=?, precio=?, stock=?, talla=?, tipo_prenda=?, tipo_corte=?, tipo_cuello=null, tipo_manga=null, material_exterior=null, nivel_abrigo=null, id_tipo=? WHERE id=?";
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prenda.getNombre());
            ps.setDouble(2, prenda.getPrecio());
            ps.setInt(3, prenda.getStock());
            ps.setInt(4, prenda.getTalla());
            ps.setString(5, prenda.getTipoPrenda());
            ps.setString(6, prenda.getTipoCorte());
            ps.setInt(7, 3);
            ps.setInt(8, prenda.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int idd){
        String sql="DELETE FROM producto WHERE id=?";
        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

