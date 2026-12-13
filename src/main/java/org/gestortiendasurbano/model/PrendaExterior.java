package org.gestortiendasurbano.model;



public class PrendaExterior extends Producto {

    private static final double FACTOR_MARGEN = 1.80;

    private String materialExterior;
    private String nivelAbrigo;

    public PrendaExterior() {
    }

    public PrendaExterior(int id, String nombre, double precio, int stock, String materialExterior, String nivelAbrigo) {
        super(id, nombre, precio, stock);
        setMaterialExterior(materialExterior);
        setNivelAbrigo(nivelAbrigo);
    }

    public String getMaterialExterior() { return materialExterior; }

    public void setMaterialExterior(String materialExterior) { this.materialExterior = materialExterior; }

    public String getNivelAbrigo() { return nivelAbrigo; }

    public void setNivelAbrigo(String nivelAbrigo) { this.nivelAbrigo = nivelAbrigo; }

    //@Override
    public double calcularPrecioVenta() {
        return Math.round(getPrecio() * FACTOR_MARGEN);
    }

    //@Override
    public String getTipo() { return "Prenda Exterior"; }
}
