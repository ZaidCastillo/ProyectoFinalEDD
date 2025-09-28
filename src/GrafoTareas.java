import java.util.*;
// Clase para implementar una estructura de grafos ponderados.
public class GrafoTareas {
    // El grafo almacena el objeto Tarea completo para acceder al tiempo.
    private Map<Integer, List<Tarea>> adjList;

    // Constructor para establecer los nodos y aristas correspondientes.
    public GrafoTareas(HashMap<String, String> tareasAsignadas, ColaPrioridad<Tarea> colaTareas, ArbolBinario arbolBinario) {
        this.adjList = new HashMap<>();

        for (Map.Entry<String, String> entry : tareasAsignadas.entrySet()) {
            String tareaDesc = entry.getKey();
            String empleadoInfo = entry.getValue();

            // Se busca la tarea original en la cola para obtener el objeto completo.
            Optional<Tarea> tareaOpt = colaTareas.buscarTareaPorDescripcion(tareaDesc);

            // Si la tarea existe,se usa directamente.
            if (tareaOpt.isPresent()) {
                Tarea tareaExistente = tareaOpt.get();

                // Se extrae el ID del empleado a analizar.
                int idIndex = empleadoInfo.lastIndexOf("ID: ") + 4;
                String idStr = empleadoInfo.substring(idIndex, empleadoInfo.length() - 1);
                int empID = Integer.parseInt(idStr);

                // Se inicializa la lista si es el primer registro para este empleado.
                if (!adjList.containsKey(empID)) {
                    adjList.put(empID, new ArrayList<>());
                }

                // Se añade el objeto Tarea completo a la lista del empleado.
                adjList.get(empID).add(tareaExistente);
            }
        }
    }


//     Método para analizar las tareas de un empleado, calcular su carga de trabajo total
//     y mostrar las tareas ordenadas por duración.
    public void analizarCargaDeTrabajo(int empId) {
        if (!adjList.containsKey(empId) || adjList.get(empId).isEmpty()) {
            System.out.println("El empleado con ID " + empId + " no tiene tareas asignadas.");
            return;
        }

        List<Tarea> tareas = adjList.get(empId);
        int cargaTotal = 0;

        // Se calculan la carga total sumando los tiempos de cada tarea.
        for (Tarea tarea : tareas) {
            cargaTotal += tarea.getTiempoEstimado();
        }

        // Se ordenan la lista de tareas de mayor a menor duración.
        tareas.sort((t1, t2) -> Integer.compare(t2.getTiempoEstimado(), t1.getTiempoEstimado()));

        System.out.println("\n-Análisis de Carga de Trabajo para Empleado ID: " + empId + "-");
        System.out.println("Carga total estimada: " + cargaTotal + " horas.");
        System.out.println("Tareas asignadas (ordenadas por duración):");

        for (Tarea tarea : tareas) {
            // Se usa el método toString() en la clase Tarea.
            System.out.println("  -> " + tarea);
        }
    }
}