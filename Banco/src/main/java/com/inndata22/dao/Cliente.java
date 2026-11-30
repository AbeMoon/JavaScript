package main.java.com.inndata22.dao;

public class Cliente {
    
    private long num_cli;
    private String nombre;
    private String ape_pat;
    private String pin;
    
    public Cliente() {
    }

    public Cliente(long num_cli, String nombre, String ape_pat, String pin) {
        this.num_cli = num_cli;
        this.nombre = nombre;
        this.ape_pat = ape_pat;
        this.pin = pin;
    }

    public long getNum_cli() {
        return num_cli;
    }

    public void setNum_cli(long num_cli) {
        this.num_cli = num_cli;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApe_pat() {
        return ape_pat;
    }

    public void setApe_pat(String ape_pat) {
        this.ape_pat = ape_pat;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    

}
