package main.java.com.inndata22;

import java.util.List;

import main.java.com.inndata22.dao.Producto;
import main.java.com.inndata22.dao.ProductoDao;

public class Main {
    public static void main(String[] args) {
        //instanciar DAO
        ProductoDao productoDao= new ProductoDao();
        List<Producto> lista= productoDao.mostrarProductos();
        //imprimir el resultado
        System.out.println("Productos");
        for(Producto p: lista){
            System.out.println("id: "+p.getId() +" | nombre: "+p.getNombre()+" | categoria "+
        p.getTipoProducto());
        }
    }
    
}
