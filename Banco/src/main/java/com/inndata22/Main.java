package main.java.com.inndata22;

import main.java.com.inndata22.dao.Cliente;
import main.java.com.inndata22.dao.ClienteDao;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        Scanner esc = new Scanner(System.in);

        long id = 0;
        
        ClienteDao clienteDao = new ClienteDao();

        try{

            List<Cliente> lista = clienteDao.listar();

            System.out.println("Clientes registrados: \n");

            if (lista.isEmpty()) {
                System.out.println("No hay clientes registrados.");
            }

            for(Cliente c : lista){
                System.out.println("Num_cli: "  + c.getNum_cli());
                System.out.println("Nombre: "   + c.getNombre());
                System.out.println("Ape_pat: "  + c.getApe_pat());
                System.out.println();
            }

            System.out.print("\nDeme el numero del cliente a buscar: ");
            id = esc.nextLong();

            Cliente encontrado = clienteDao.buscarPorNumero(id);

            if (encontrado != null) {

                System.out.println("\nCliente encontrado:");
                System.out.println("Número: " + encontrado.getNum_cli());
                System.out.println("Nombre: " + encontrado.getNombre());
                System.out.println("Apellido: " + encontrado.getApe_pat());

            } else {
                System.out.println("No se encontró el cliente.");
            }

        } catch(SQLException e){
                System.out.println("Error al consultar los clientes: " + e.getMessage());
        };
        
        esc.close();

    }

}
