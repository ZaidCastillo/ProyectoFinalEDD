import java.util.*;

public class GrafoTareas {
    // El grafo se representa como un mapa de empleados a sus tareas asignadas
    private Map<Integer, List<String>> adjList;

    public GrafoTareas(HashMap<String, String> tareasAsignadas, ArbolBinario arbolBinario) {
        this.adjList = new HashMap<>();
        // Poblar el grafo con los empleados y sus tareas
        for (Map.Entry<String, String> entry : tareasAsignadas.entrySet()) {
            String tareaDesc = entry.getKey();
            String empleadoInfo = entry.getValue();

            // Extraer el ID del empleado de la cadena de información
            int idIndex = empleadoInfo.lastIndexOf("ID: ") + 4;
            String idStr = empleadoInfo.substring(idIndex, empleadoInfo.length() - 1);
            int empID = Integer.parseInt(idStr);

            // Añadir la tarea a la lista de tareas del empleado
            if (!adjList.containsKey(empID)) {
                adjList.put(empID, new ArrayList<>());
            }
            adjList.get(empID).add(tareaDesc);
        }
    }

    /**
     * Realiza un recorrido BFS del grafo a partir de un empleado.
     * Muestra las tareas asignadas a ese empleado.
     *
     * @param startId El ID del empleado desde donde iniciar el recorrido.
     */
    public void recorrerGrafoBFS(int startId) {
        if (!adjList.containsKey(startId)) {
            System.out.println("El empleado con ID " + startId + " no tiene tareas asignadas para recorrer.");
            return;
        }

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(startId);
        visited.add(startId);

        System.out.println("\nRecorrido BFS de asignaciones desde el empleado con ID: " + startId);

        while (!queue.isEmpty()) {
            int currentEmpId = queue.poll();
            System.out.println("- Empleado (ID: " + currentEmpId + ") tiene asignado:");

            if (adjList.containsKey(currentEmpId)) {
                List<String> tareas = adjList.get(currentEmpId);
                for (String tarea : tareas) {
                    System.out.println("  -> Tarea: " + tarea);
                }
            }
        }
    }
}