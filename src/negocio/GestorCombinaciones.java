package negocio;

import modelo.Componente;
import modelo.ComputadoraPreconfigurada;
import java.util.ArrayList;

// Módulo 3 - Responsable: David Toapanta [cite: 14, 55]
public class GestorCombinaciones {
    private ArrayList<ComputadoraPreconfigurada> pcsPredeterminadas;

    public GestorCombinaciones() {
        this.pcsPredeterminadas = new ArrayList<>();
    }

    public void registrarPCPreconfigurada(String nombre, Componente cpu, Componente gpu, double precio) {
        pcsPredeterminadas.add(new ComputadoraPreconfigurada(nombre, cpu, gpu, precio));
    }

    // Regla de negocio: Sugerencia proactiva basada en el presupuesto máximo [cite: 58]
    public Componente sugerirMejoraProactiva(Componente compActual, double presupuestoMax, GestorComponentes gc) {
        Componente mejorAlternativa = compActual;

        for (Componente comp : gc.getListaComponentes()) {
            if (comp.getPrecio() <= presupuestoMax && comp.getFrecuencia() > mejorAlternativa.getFrecuencia()) {
                mejorAlternativa = comp;
            }
        }
        return mejorAlternativa;
    }

    public ArrayList<ComputadoraPreconfigurada> getPcsPredeterminadas() {
        return pcsPredeterminadas;
    }
}
