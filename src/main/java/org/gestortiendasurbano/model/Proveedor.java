package org.gestortiendasurbano.model;

public class Proveedor {
    private int idProveedor;
    private String nombreProveedor;
    private String correoProveedor;
    private String telefonoProveedor;
    
    public Proveedor(){
    }

    public Proveedor(int idProveedor, String nombreProveedor, String correoProveedor, String telefonoProveedor) {
        this.idProveedor = idProveedor;
        this.nombreProveedor = nombreProveedor;
        this.correoProveedor = correoProveedor;
        this.telefonoProveedor = telefonoProveedor;
    }

    public int getidProveedor() {
        return idProveedor;
    }

    public voidProveedor setidProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getnombreProveedor() {
        return nombreProveedor;
    }

    public voidProveedor setnombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public String getcorreoProveedor() {
        return correoProveedor;
    }

    public voidProveedor setcorreoProveedor(String correoProveedor) {
        this.correoProveedor = correoProveedor;
    }

    public String gettelefonoProveedor() {
        return telefonoProveedor;
    }

    public voidProveedor settelefonoProveedor(String telefonoProveedor) {
        this.telefonoProveedor = telefonoProveedor;
    }
}
