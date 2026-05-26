package modelo;

public class Usuario {
    private String username;
    private String rango; // "Usuario Novato" o "Crítico Experto"
    private int totalVotosUtiles;

    public Usuario(String username) {
        this.username = username;
        this.rango = "Usuario Novato";
        this.totalVotosUtiles = 0;
    }

    public void agregarVotosUtiles(int cantidad) {
        this.totalVotosUtiles += cantidad;
    }

    // Getters y Setters
    public String getUsername() { return username; }
    public String getRango() { return rango; }
    public void setRango(String rango) { this.rango = rango; }
    public int getTotalVotosUtiles() { return totalVotosUtiles; }
}
