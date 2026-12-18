package org.gestortiendasurbano.model;



public class PrendaExterior extends Producto implements Calculable {

    private String talla;

    private String materialExterior;
    private String nivelAbrigo;

    public PrendaExterior() {
    }

    public PrendaExterior(int id, String sku, String nombre, double precio, int stock, String talla, String materialExterior, String nivelAbrigo) {
        super(id, sku, nombre, precio, stock);
        setTalla(talla);
        setMaterialExterior(materialExterior);
        setNivelAbrigo(nivelAbrigo);
    }

    public String getTalla() { return talla; }

    public void setTalla(String talla) { this.talla = talla; }

    public String getMaterialExterior() { return materialExterior; }

    public void setMaterialExterior(String materialExterior) { this.materialExterior = materialExterior; }

    public String getNivelAbrigo() { return nivelAbrigo; }

    public void setNivelAbrigo(String nivelAbrigo) { this.nivelAbrigo = nivelAbrigo; }

    @Override
    public double calcularPrecioVenta() {
        return Math.round(getCostoAdquisicion() * 1.80);
    }

    @Override
    public String getTipo() { return "Prenda Exterior"; }
}
