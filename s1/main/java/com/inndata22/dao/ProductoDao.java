package main.java.com.inndata22.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.com.inndata22.conexion.ConexionBD;

public class ProductoDao {

    public List<Producto> mostrarProductos(){

        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT producto_id,nombre,tipo_producto FROM producto";

        try(Connection conn = ConexionBD.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);    
            //stmn.executeQuery();
            ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    Producto producto = new Producto();
                    //producto.setId(rs.getLong("producto_id"));
                    producto.setId(rs.getLong("producto_id"));

                    productos.add(producto);
                }

        }catch(SQLException e){
            //e.printStackTrace();
            System.out.println("Error: " + e.getMessage());
        }

        return productos;
    }

    public List<Producto> buscarId(long id){

        List<Producto> productos = new ArrayList<>();


        String sql = "SELECT producto_id, nombre, tipo_producto " +
                    "FROM producto WHERE producto_id = ?";

        try(Connection conn = ConexionBD.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

                stmt.setLong(1, id);

                try(ResultSet rs = stmt.executeQuery()){
                       while (rs.next()) {         
                        
                        Producto producto = new Producto();
                        
                        //if(producto.getId() == id){

                            producto.setId(rs.getLong("producto_id"));
                            producto.setNombre(rs.getString("nombre"));
                            producto.setTipoProducto(rs.getString("tipo_producto"));

                            productos.add(producto);
    
                        }

                }
            

            }catch (SQLException e){
            System.out.println("Error: " + e.getMessage());
        }

        return productos;

    }
    
}
