package org.gestortiendasurbano.model;



public class PrendaSuperior extends Producto {

    private static final double FACTOR_MARGEN = 1.60;

    private String tipoCuello;
    private String tipoManga;

    public PrendaSuperior() {
    }

    public PrendaSuperior(int id, String nombre, double precio, int stock, String tipoCuello, String tipoManga) {
        super(id, nombre, precio, stock);
        setTipoCuello(tipoCuello);
        setTipoManga(tipoManga);
    }

    public String getTipoCuello() { return tipoCuello; }

    public void setTipoCuello(String tipoCuello) { this.tipoCuello = tipoCuello; }

    public String getTipoManga() { return tipoManga; }

    public void setTipoManga(String tipoManga) { this.tipoManga = tipoManga; }

    //@Override
    public double calcularPrecioVenta() {
        return Math.round(getPrecio() * FACTOR_MARGEN);
    }

    //@Override
    public String getTipo() { return "Prenda Superior"; }
}
