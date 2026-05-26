package negocio;

import modelo.Componente;

public class CargadorDatosUtil {

    public static void cargarHardwarePredeterminado(GestorComponentes gc) {
        // Datos iniciales de hardware para pruebas en consola
        gc.registrarComponente(new Componente("Intel i9 14900K", "Intel", 580.0, 5.8, "Raptor Lake", 125));
        gc.registrarComponente(new Componente("Ryzen 5 5600X", "AMD", 160.0, 3.7, "Zen 3", 65));
        gc.registrarComponente(new Componente("Intel i3 12100F", "Intel", 95.0, 3.3, "Alder Lake", 60));
    }

    public static void cargarCatalogoPCs(GestorCombinaciones gcom, GestorComponentes gc) {
        if (gc.getListaComponentes().size() >= 2) {
            Componente cpuHigh = gc.getListaComponentes().get(0);
            Componente cpuLow = gc.getListaComponentes().get(2);

            // Inyección de computadoras completas preconfiguradas para contrastar
            gcom.registrarPCPreconfigurada("Gamer Ultra Pro 2026", cpuHigh, cpuHigh, 2500.0);
            gcom.registrarPCPreconfigurada("Oficina Económica", cpuLow, cpuLow, 450.0);
        }
    }
}