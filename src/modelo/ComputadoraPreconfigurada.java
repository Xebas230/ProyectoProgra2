
package modelo;

public class ComputadoraPreconfigurada {
    private String nombreModelo;
    private Componente cpu;
    private Componente gpu;
    private double precioEnsamblado;

    public ComputadoraPreconfigurada(String nombreModelo, Componente cpu, Componente gpu, double precioEnsamblado) {
        this.nombreModelo = nombreModelo;
        this.cpu = cpu;
        this.gpu = gpu;
        this.precioEnsamblado = precioEnsamblado;
    }

    // Getters
    public String getNombreModelo() { return nombreModelo; }
    public Componente getCpu() { return cpu; }
    public Componente getGpu() { return gpu; }
}