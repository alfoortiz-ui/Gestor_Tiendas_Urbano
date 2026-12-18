
package org.gestortiendasurbano.model;

public abstract class Producto implements Calculable {
    private int id;
    private String sku;
    private String nombre;
    private double costoAdquisicion;
    private int stock;

    public Producto() {
    }

    public Producto(int id, String sku, String nombre, double costoAdquisicion, int stock) {
        this.id = id;
        this.sku = sku;
        this.nombre = nombre;
        this.costoAdquisicion = costoAdquisicion;
        this.stock = stock;
    }

    public double calcularPrecioVenta(double porcentajeDescuento) {
        double precioBase = calcularPrecioVenta();
        return Math.round(precioBase * (1 - (porcentajeDescuento / 100.0)));
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return costoAdquisicion;
    }

    public void setPrecio(double precio) {
        setCostoAdquisicion(precio);
    }

    public double getCostoAdquisicion() { return costoAdquisicion; }

    public void setCostoAdquisicion(double costoAdquisicion) {
        if (costoAdquisicion <= 0) throw new IllegalArgumentException("El costo de adquisición debe ser mayor que cero.");
        this.costoAdquisicion = costoAdquisicion;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}
