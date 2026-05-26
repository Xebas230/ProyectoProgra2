package interfaz;

import negocio.*;
import modelo.*;
import java.util.Scanner;

public class MenuConsoleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instancia de los 4 controladores de negocio
        GestorComponentes gc = new GestorComponentes();
        GestorRottentometer gr = new GestorRottentometer();
        GestorCombinaciones gcom = new GestorCombinaciones();
        GestorUsuarios gu = new GestorUsuarios();

        // Carga de datos de prueba predeterminados
        CargadorDatosUtil.cargarHardwarePredeterminado(gc);
        CargadorDatosUtil.cargarCatalogoPCs(gcom, gc);

        int opcion = 0;
        do {
            System.out.println("*** ROTTEN TOMATOES DE PC - CONSOLA ***");
            System.out.println("1. Registrar nuevo Componente (Módulo 1 - Kevin)");
            System.out.println("2. Calificar y calcular Rottentometer (Módulo 2 - Sebastian)");
            System.out.println("3. Solicitar Sugerencia de Mejora (Módulo 3 - David)");
            System.out.println("4. Publicar Reseña y Evaluar Rango (Módulo 4 - Mateo)");
            System.out.println("5. Ver Catálogo General y PCs Ensambladas (Soporte)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar búfer

            switch (opcion) {
                case 1:
                    System.out.println("\n*** MÓDULO 1: GESTIÓN DE COMPONENTES ***");
                    System.out.print("Nombre del componente (ej. Ryzen 7 7800X3D): ");
                    String nombre = scanner.nextLine();
                    System.out.print("Marca (Intel/AMD/NVIDIA): ");
                    String marca = scanner.nextLine();
                    System.out.print("Precio ($): ");
                    double precio = scanner.nextDouble();
                    System.out.print("Frecuencia Base (GHz): ");
                    double frec = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Arquitectura: ");
                    String arq = scanner.nextLine();
                    System.out.print("TDP (Watts): ");
                    int tdp = scanner.nextInt();

                    Componente nuevoComp = new Componente(nombre, marca, precio, frec, arq, tdp);
                    gc.registrarComponente(nuevoComp);
                    System.out.println("\n[ÉXITO] Componente guardado.");
                    System.out.println("-> Gama asignada automáticamente: [" + nuevoComp.getGama() + "]");
                    break;

                case 2:
                    System.out.println("\n*** MÓDULO 2: SISTEMA ROTTENTOMETER ***");
                    if (gc.getListaComponentes().isEmpty()) {
                        System.out.println("No hay componentes en el sistema.");
                        break;
                    }
                    System.out.println("Seleccione el número de componente a calificar:");
                    for (int i = 0; i < gc.getListaComponentes().size(); i++) {
                        System.out.println((i + 1) + ". " + gc.getListaComponentes().get(i).getNombre());
                    }
                    int compSel = scanner.nextInt() - 1;

                    if (compSel >= 0 && compSel < gc.getListaComponentes().size()) {
                        Componente c = gc.getListaComponentes().get(compSel);
                        System.out.println("Tipo de crítico: 1. Experto Certificado | 2. Usuario Común");
                        int tipoC = scanner.nextInt();
                        System.out.print("Ingrese calificación (1 al 100): ");
                        int nota = scanner.nextInt();

                        if (tipoC == 1) c.getCalificacionesExpertos().add(nota);
                        else c.getCalificacionesUsuarios().add(nota);

                        double scorePonderado = gr.calcularPuntuacionPonderada(c);
                        System.out.println("\n[MÉTRICA] Calificación registrada.");
                        System.out.printf("-> Puntuación Ponderada Actual del Rottentometer (70%% Exp / 30%% User): %.2f%%\n", scorePonderado);
                    } else {
                        System.out.println("Selección inválida.");
                    }
                    break;

                case 3:
                    System.out.println("\n*** MÓDULO 3: ANALIZADOR DE COMBINACIONES ***");
                    if (gc.getListaComponentes().isEmpty()) {
                        System.out.println("No hay componentes base registrados.");
                        break;
                    }
                    System.out.println("Seleccione su componente actual:");
                    for (int i = 0; i < gc.getListaComponentes().size(); i++) {
                        System.out.println((i + 1) + ". " + gc.getListaComponentes().get(i).getNombre() + " ($" + gc.getListaComponentes().get(i).getPrecio() + ")");
                    }
                    int actualSel = scanner.nextInt() - 1;
                    System.out.print("Ingrese su presupuesto máximo total para la mejora ($): ");
                    double presupuesto = scanner.nextDouble();

                    if (actualSel >= 0 && actualSel < gc.getListaComponentes().size()) {
                        Componente actual = gc.getListaComponentes().get(actualSel);
                        Componente sugerido = gcom.sugerirMejoraProactiva(actual, presupuesto, gc);

                        if (sugerido.equals(actual)) {
                            System.out.println("\n[ANALIZADOR] Con tu presupuesto de $" + presupuesto + ", tu componente actual sigue siendo tu mejor opción dentro del catálogo.");
                        } else {
                            System.out.println("\n[SUGERENCIA ENCONTRADA]");
                            System.out.println("-> Cambia a: " + sugerido.getNombre() + " | Precio: $" + sugerido.getPrecio() + " | Frecuencia: " + sugerido.getFrecuencia() + "GHz");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n*** MÓDULO 4: PERFIL Y REPUTACIÓN ***");
                    System.out.print("Ingrese su nombre de usuario de la comunidad: ");
                    String nick = scanner.nextLine();
                    Usuario user = gu.obtenerOCrearUsuario(nick);
                    System.out.println("Tu rango actual es: [" + user.getRango() + "]");

                    System.out.println("\nEscriba su reseña técnica (REQUISITO: Incluir al menos 3 datos técnicos, ej: 'GHz', 'GB', 'TDP' o 'Cores'):");
                    String textoReseña = scanner.nextLine();

                    if (gu.validarTextoReseña(textoReseña)) {
                        System.out.println("\n[APROBADA] Reseña publicada con éxito por contener suficiente peso técnico.");
                        // Simulamos que la comunidad interactúa y le da 20 votos útiles para probar la regla de negocio
                        System.out.println("[SIMULACIÓN] La comunidad ha marcado tu reseña como útil (+20 votos)...");
                        user.agregarVotosUtiles(20);
                        gu.verificarPromocionAutomatica(user);
                    } else {
                        System.out.println("\n[RECHAZADA] Error: Comentario muy superficial. Debe especificar métricas de hardware (ej: GHz, GB, TDP).");
                    }
                    break;

                case 5:
                    System.out.println("\n*** CATÁLOGO GLOBAL EN MEMORIA ***");
                    System.out.println(">> Componentes individuales:");
                    for (Componente c : gc.getListaComponentes()) {
                        System.out.println(" - " + c.getNombre() + " | Gama: " + c.getGama() + " | Precio: $" + c.getPrecio());
                    }
                    System.out.println("\n>> PCs Preconfiguradas en Sistema para contrastar:");
                    for (ComputadoraPreconfigurada pc : gcom.getPcsPredeterminadas()) {
                        System.out.println(" - Modelo: " + pc.getNombreModelo() + " [CPU de fábrica: " + pc.getCpu().getNombre() + "]");
                    }
                    break;

                case 6:
                    System.out.println("Finalizando ejecución del prototipo de consola.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}