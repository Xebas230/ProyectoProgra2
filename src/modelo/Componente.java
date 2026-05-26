package modelo;

import java.util.ArrayList;

public class Componente {
    private String nombre;
    private String marca;
    private double precio;
    private double frecuencia; // En GHz
    private String arquitectura;
    private int tdp;
    private String gama; // Entry, Mid, High-End
    private ArrayList<Integer> calificacionesExpertos;
    private ArrayList<Integer> calificacionesUsuarios;

    public Componente(String nombre, String marca, double precio, double frecuencia, String arquitectura, int tdp) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.frecuencia = frecuencia;
        this.arquitectura = arquitectura;
        this.tdp = tdp;
        this.gama = "Sin Clasificar";
        this.calificacionesExpertos = new ArrayList<>();
        this.calificacionesUsuarios = new ArrayList<>();
    }

    // Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecio() {
        return precio;
    }

    public double getFrecuencia() {
        return frecuencia;
    }

    public String getArquitectura() {
        return arquitectura;
    }

    public int getTdp() {
        return tdp;
    }

    public String getGama() {
        return gama;
    }

    public void setGama(String gama) {
        this.gama = gama;
    }

    public ArrayList<Integer> getCalificacionesExpertos() {
        return calificacionesExpertos;
    }

    public ArrayList<Integer> getCalificacionesUsuarios() {
        return calificacionesUsuarios;
    }
}
