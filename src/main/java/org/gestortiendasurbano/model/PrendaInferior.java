package org.gestortiendasurbano.model;

public class PrendaInferior extends Producto implements Calculable {

    private int talla;
    private String tipoPrenda;
    private String tipoCorte;

    public PrendaInferior() {
    }

    public PrendaInferior(int id, String sku, String nombre, double precio, int stock, int talla, String tipoPrenda, String tipoCorte) {
        super(id, sku, nombre, precio, stock);
        setTalla(talla);
        setTipoPrenda(tipoPrenda);
        setTipoCorte(tipoCorte);
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public String getTipoPrenda() {
        return tipoPrenda;
    }

    public void setTipoPrenda(String tipoPrenda) {
        this.tipoPrenda = tipoPrenda;
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        this.tipoCorte = tipoCorte;
    }

    @Override
    public double calcularPrecioVenta() {
        return Math.round(getCostoAdquisicion() * 1.80);
    }

    @Override
    public String getTipo() { return "Prenda Inferior"; }
}
