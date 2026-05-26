package negocio;

import modelo.Componente;
import java.util.ArrayList;

// Módulo 1 - Responsable: Kevin Estrella [cite: 14, 46]
public class GestorComponentes {
    private ArrayList<Componente> listaComponentes;

    public GestorComponentes() {
        this.listaComponentes = new ArrayList<>();
    }

    public void registrarComponente(Componente comp) {
        // Lógica de negocio integrada: Clasificación automática antes de guardar [cite: 49]
        comp.setGama(clasificarGamaAutomatica(comp));
        listaComponentes.add(comp);
    }

    public String clasificarGamaAutomatica(Componente comp) {
        // Evalúa la frecuencia para asignar la etiqueta automática [cite: 49]
        if (comp.getFrecuencia() >= 4.2) {
            return "High-End";
        } else if (comp.getFrecuencia() >= 3.2) {
            return "Mid";
        } else {
            return "Entry";
        }
    }

    public ArrayList<Componente> getListaComponentes() {
        return listaComponentes;
    }
}
