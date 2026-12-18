package org.gestortiendasurbano.model;



public class PrendaSuperior extends Producto implements Calculable {

    private String talla;

    private String tipoCuello;
    private String tipoManga;

    public PrendaSuperior() {
    }

    public PrendaSuperior(int id, String sku, String nombre, double precio, int stock, String talla, String tipoCuello, String tipoManga) {
        super(id, sku, nombre, precio, stock);
        setTalla(talla);
        setTipoCuello(tipoCuello);
        setTipoManga(tipoManga);
    }

    public String getTalla() { return talla; }

    public void setTalla(String talla) { this.talla = talla; }

    public String getTipoCuello() {
        return tipoCuello;
    }

    public void setTipoCuello(String tipoCuello) {
        this.tipoCuello = tipoCuello;
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        this.tipoManga = tipoManga;
    }

    @Override
    public double calcularPrecioVenta() {
        return Math.round(getCostoAdquisicion() * 1.60);
    }

    @Override
    public String getTipo() { return "Prenda Superior"; }
}
