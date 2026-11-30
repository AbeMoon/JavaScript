package main.java.com.inndata22.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.com.inndata22.conexiones.ConexionBD;

public class ClienteDao {

    public List<Cliente> listar(){

        List<Cliente> clientes = new ArrayList<>();


        String sql = "SELECT num_cli, nombre, ape_pat, pin FROM cliente";
        
        try(Connection conn = ConexionBD.getConnection();
            PreparedStatement stmn = conn.prepareStatement(sql);
            ResultSet rs = stmn.executeQuery()){
                while(rs.next()){

                    Cliente cliente = new Cliente();

                    cliente.setNum_cli(rs.getLong("num_cli"));
                    cliente.setNombre(rs.getString("nombre"));
                    cliente.setApe_pat(rs.getString("ape_pat"));
                    cliente.setPin(rs.getString("pin"));
                    
                    clientes.add(cliente);
                }
            }catch (SQLException e){
                System.out.println("Error: " + e.getMessage());   
            }

        return clientes;
    }

    public Cliente buscarPorNumero(long numCli) throws SQLException{

        String sql = """
            SELECT num_cli, nombre, ape_pat, pin
            FROM cliente
            WHERE num_cli = ?
        """;

        try(Connection conn = ConexionBD.getConnection();
            PreparedStatement stmn = conn.prepareStatement(sql)){

               stmn.setLong(1, numCli);
               
               try(ResultSet rs  = stmn.executeQuery()){

                if (rs.next()){

                    Cliente cliente = new Cliente();

                    cliente.setNum_cli(rs.getLong("num_cli"));
                    cliente.setNombre(rs.getString("nombre"));
                    cliente.setApe_pat(rs.getString("ape_pat"));

                    return cliente;

                    }   

               }

            } catch (SQLException e){
                System.out.println("Error: " + e.getMessage());
            }

        return null;

    }

}
