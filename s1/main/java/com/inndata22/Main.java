package main.java.com.inndata22;

//import java.util.List;
import main.java.com.inndata22.dao.Producto;
import main.java.com.inndata22.dao.ProductoDao;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner esc = new Scanner(System.in);

        long id;
        
        ProductoDao productoDao = new ProductoDao();

        //List<Producto> lista = productoDao.mostrarProductos();

         
        //System.out.println("Productos: ");
        //for(Producto p: lista){
            //System.out.println("id: " + p.getId());
        //}
            

        System.out.print("Deme el id del producto que desea buscar: ");
        id = esc.nextLong();

        List<Producto> resultado = productoDao.buscarId(id);

        //if (producto != null) {
        for(Producto pb : resultado){
            System.out.println("\nProducto encontrado:");
            //System.out.println("Id: " + producto.getId());
            System.out.println("Nombre: " + pb.getNombre()); }
            //System.out.println("Tipo: " + producto.getTipoProducto());
        //} else {
          //  System.out.println("\nNo se encontró ningún producto con ese ID.");
        //}

        /* 
        List<Producto> enco = productoDao.buscarId(id);

        for(Producto pr: enco){
            System.out.println("nombre: " + pr.getNombre());
        }*/

        esc.close();
    }
}
