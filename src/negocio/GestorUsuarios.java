package negocio;

import modelo.Usuario;
import java.util.ArrayList;

// Módulo 4 - Responsable: Mateo Bedon
public class GestorUsuarios {
    private ArrayList<Usuario> listaUsuarios;

    public GestorUsuarios() {
        this.listaUsuarios = new ArrayList<>();
    }

    public Usuario obtenerOCrearUsuario(String username) {
        for (Usuario u : listaUsuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        Usuario nuevo = new Usuario(username);
        listaUsuarios.add(nuevo);
        return nuevo;
    }

    public boolean validarTextoReseña(String texto) {
        String txt = texto.toLowerCase();
        int criteriosTecnicos = 0;

        // Regla de negocio: Busca palabras clave técnicas para validar sustento
        if (txt.contains("ghz")) criteriosTecnicos++;
        if (txt.contains("gb") || txt.contains("vram")) criteriosTecnicos++;
        if (txt.contains("tdp") || txt.contains("watts") || txt.contains("w")) criteriosTecnicos++;
        if (txt.contains("núcleos") || txt.contains("cores")) criteriosTecnicos++;

        return criteriosTecnicos >= 3; // Requiere al menos 3 especificaciones
    }

    public void verificarPromocionAutomatica(Usuario user) {
        // Regla de negocio: Ascenso automático al alcanzar 20 votos útiles
        if (user.getTotalVotosUtiles() >= 20 && user.getRango().equals("Usuario Novato")) {
            user.setRango("Crítico Experto");
            System.out.println("\n[SISTEMA] ¡PROMOCIÓN AUTOMÁTICA! El usuario '" + user.getUsername() + "' ha sido ascendido a [Crítico Experto].");
        }
    }
}
