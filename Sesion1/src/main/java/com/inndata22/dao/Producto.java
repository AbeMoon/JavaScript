package main.java.com.inndata22.dao;

/**
 * Producto
 */
public class Producto {
    private Long id;
    private String nombre;
    private String tipo_producto;
    public Producto(Long id, String nombre, String tipo_producto) {
        this.id = id;
        this.nombre = nombre;
        this.tipo_producto = tipo_producto;
    }
    public Producto() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long producto_id) {
        this.id = producto_id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getTipoProducto() {
        return tipo_producto;
    }
    public void setTipoProducto(String tipo_producto) {
        this.tipo_producto = tipo_producto;
    }

    

}
