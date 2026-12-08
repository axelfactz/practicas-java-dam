import java.util.ArrayList;
import java.util.Scanner;

public class GestorTareas {
    private static ArrayList<Tarea> listaTareas = new ArrayList<>();
    private static int contadorId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        // Datos iniciales de prueba
        listaTareas.add(new Tarea(contadorId++, "Configurar repositorio en GitHub", "Alta"));
        listaTareas.add(new Tarea(contadorId++, "Repasar consultas JOIN en SQL", "Media"));

        while (opcion != 4) {
            System.out.println("\n--- GESTOR DE TAREAS (DAM) ---");
            System.out.println("1. Listar tareas");
            System.out.println("2. Añadir nueva tarea");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
            } else {
                System.out.println("Por favor, introduce un número válido.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    listarTareas();
                    break;
                case 2:
                    System.out.print("Título de la tarea: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Prioridad (Alta/Media/Baja): ");
                    String prioridad = scanner.nextLine();
                    listaTareas.add(new Tarea(contadorId++, titulo, prioridad));
                    System.out.println("Tarea añadida correctamente.");
                    break;
                case 3:
                    listarTareas();
                    System.out.print("Introduce el ID de la tarea completada: ");
                    int idBuscar = scanner.nextInt();
                    scanner.nextLine();
                    completarTarea(idBuscar);
                    break;
                case 4:
                    System.out.println("Saliendo del gestor...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    private static void listarTareas() {
        System.out.println("\nListado actual:");
        if (listaTareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            for (Tarea t : listaTareas) {
                System.out.println(t);
            }
        }
    }

    private static void completarTarea(int id) {
        for (Tarea t : listaTareas) {
            if (t.getId() == id) {
                t.marcarCompletada();
                System.out.println("Tarea #" + id + " marcada como completada.");
                return;
            }
        }
        System.out.println("No se encontró ninguna tarea con ID " + id);
    }
}