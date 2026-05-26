package negocio;

import modelo.Componente;

// Módulo 2 - Responsable: Sebastian Lizarzaburu [cite: 14, 50]
public class GestorRottentometer {

    public double calcularPuntuacionPonderada(Componente comp) {
        if (comp.getCalificacionesExpertos().isEmpty() && comp.getCalificacionesUsuarios().isEmpty()) {
            return 0.0;
        }

        double sumaExpertos = 0;
        for (int nota : comp.getCalificacionesExpertos()) sumaExpertos += nota;
        double promedioExpertos = comp.getCalificacionesExpertos().isEmpty() ? 0 : sumaExpertos / comp.getCalificacionesExpertos().size();

        double sumaUsuarios = 0;
        for (int nota : comp.getCalificacionesUsuarios()) sumaUsuarios += nota;
        double promedioUsuarios = comp.getCalificacionesUsuarios().isEmpty() ? 0 : sumaUsuarios / comp.getCalificacionesUsuarios().size();

        // Regla de Negocio: 70% Críticos Expertos y 30% Usuarios [cite: 52]
        return (promedioExpertos * 0.70) + (promedioUsuarios * 0.30);
    }
}
