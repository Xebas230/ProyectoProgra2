package interfaz;

import negocio.GestorComponentes;
import negocio.GestorCombinaciones;
import negocio.CargadorDatosUtil;
import modelo.Componente;
import modelo.ComputadoraPreconfigurada;
import java.util.Scanner;

public class MenuConsoleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instancia de los controladores de la capa de negocio
        GestorComponentes gc = new GestorComponentes();
        GestorCombinaciones gcom = new GestorCombinaciones();

        // Ejecución de la precarga masiva utilitaria (Data Seeding)
        CargadorDatosUtil.cargarHardwarePredeterminado(gc);
        CargadorDatosUtil.cargarCatalogoPCs(gcom, gc);

        int opcion = 0;
        do {
            System.out.println("\n*** ROTTEN TOMATOES PC ***");
            System.out.println("1. Listar Componentes y Ver Gama Automática (Módulo 1)");
            System.out.println("2. Consultar Equipos Preconfigurados Base (Módulo 3)");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n*** CATÁLOGO DE COMPONENTES REGISTRADOS ***");
                    for (Componente c : gc.getListaComponentes()) {
                        System.out.println("- " + c.getNombre() + " | Marca: " + c.getMarca() + " | Frecuencia: " + c.getFrecuencia() + "GHz | GAMA CALCULADA: [" + c.getGama() + "]");
                    }
                    break;
                case 2:
                    System.out.println("\n*** CONFIGURACIONES PREENSAMBLADAS DE REFERENCIA ***");
                    for (ComputadoraPreconfigurada pc : gcom.getPcsPredeterminadas()) {
                        System.out.println("Modelo: " + pc.getNombreModelo() + " | CPU Asignada: " + pc.getCpu().getNombre());
                    }
                    break;
                case 3:
                    System.out.println("Cerrando el sistema de evaluación.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);

        scanner.close();
    }
}
