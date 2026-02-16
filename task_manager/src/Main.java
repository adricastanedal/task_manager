import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Main {

    private static ArrayList<Task> tasks = new ArrayList<>();
    private static int idCounter = 1;

    public static void main(String[] args) {

        int option;

        do {

            option = readInt(
                    "===== MENÚ DE TAREAS =====\n"
                            + "1. Crear tarea\n"
                            + "2. Eliminar tarea\n"
                            + "3. Buscar tarea\n"
                            + "4. Listar tareas\n"
                            + "5. Salir\n"
                            + "Seleccione una opción:"
            );

            switch (option) {

                case 1:
                    createTask();
                    break;

                case 2:
                    deleteTask();
                    break;

                case 3:
                    searchTask();
                    break;

                case 4:
                    listTasks();
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }

        } while (option != 5);
    }

    // Por implementar (YO)
    private static void createTask() {

    }

    // Por implementar (JUAN)
    private static void deleteTask() {
    }

    // Por implementar (JUAN)
    private static void searchTask() {

    }

    // Por implementar (JUAN)
    private static void listTasks() {
    }

    // Método para leer texto
    private static String readString(String message) {
        return JOptionPane.showInputDialog(message);
    }

    // Método para leer número
    private static int readInt(String message) {
        try {
            return Integer.parseInt(JOptionPane.showInputDialog(message));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número válido.");
            return -1;
        }
    }

}