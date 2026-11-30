package main.java.com.inndata22.dao;

public class Producto {

    private long id;
    private int cantidad;
    private String tipoProducto;
    private String nombre;

    public Producto(){

    }

    public Producto(long id, int cantidad, String tipoProducto, String nombre) {
        this.id = id;
        this.cantidad = cantidad;
        this.tipoProducto = tipoProducto;
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}
