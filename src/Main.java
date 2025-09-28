import java.util.*;
// Clase Main principal
public class Main {
    // Atributos globales a utilizar
    private final static Scanner scanner = new Scanner(System.in);
    private static ArbolBinario arbolBinario = new ArbolBinario();
    private static ColaPrioridad<Tarea> colaPrioridad = new ColaPrioridad<Tarea>();
    private static Pila pila = new Pila();
    private static HashMap<String, String> tareasAsignadas = new HashMap<>();

    public static void main(String[] args) {
        boolean seguir = true;

        // Menú principal de la empresa.
        while (seguir) {
            try {
                System.out.println("\n-Bienvenido a AACUDYN-");
                System.out.println("1. Registrar Empleado");
                System.out.println("2. Departamentos (Procesos/Mantenimiento/Asignación)");
                System.out.println("3. Estadísticas de Trabajo (D.V. / Grafos)");
                System.out.println("4. Terminar Turno");
                System.out.print("Seleccione una opción: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        registrarEmpleado(arbolBinario);
                        break;
                    case 2:
                        menuDepartamentos(colaPrioridad, pila);
                        break;
                    case 3:
                        mostrarEstadisticas();
                        break;
                    case 4:
                        System.out.println("¡Hoy hiciste un buen trabajo! Cerrando sistema...");
                        seguir = false;
                        break;
                    default:
                        throw new IllegalArgumentException("Opción no válida. Intente de 1 a 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // Menú para registrar empleados que toma los datos necesarios para crear la clase y después insertarlo
    // en el árbol binario.
    private static void registrarEmpleado(ArbolBinario arbolBinario) {
        try {

            System.out.println("\n-REGISTRO DE EMPLEADO-");
            System.out.print("ID de Empleado (int): ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Departamento (Procesos o Mantenimiento): ");
            String dept = scanner.nextLine();

            if (arbolBinario.buscarEmpleado(id) != null) {
                throw new IllegalArgumentException("El ID ya existe.");
            }
            if (!dept.equalsIgnoreCase("Procesos") && !dept.equalsIgnoreCase("Mantenimiento")) {
                throw new IllegalArgumentException("Departamento no válido.");
            }

            arbolBinario.insertarElemento(new Empleado(id, nombre, dept));
            System.out.println("Empleado " + nombre + " registrado en el árbol binario.");

        } catch (InputMismatchException e) {
            System.out.println("Error: El ID debe ser un número entero.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Menú de departamentos que permite seleccionar el departamento que se quiere actualizar o asignar actividades
    // a los empleados en función de su departamento.
    private static void menuDepartamentos(ColaPrioridad<Tarea> colaPrioridad, Pila pila) {
        boolean subMenu = true;
        while (subMenu) {
            try {
                System.out.println("\n-DEPARTAMENTOS-");
                System.out.println("1. Procesos (Agregar/Atender Tarea)");
                System.out.println("2. Mantenimiento (Reportar/Atender Falla)");
                System.out.println("3. Asignar Actividad");
                System.out.println("4. Volver al menú principal");
                System.out.print("Selecciona una opción: ");

                int depOpc = scanner.nextInt();
                scanner.nextLine();

                switch (depOpc) {
                    case 1:
                        menuProcesos(colaPrioridad);
                        break;
                    case 2:
                        menuMantenimiento();
                        break;
                    case 3:
                        asignarTarea();
                        break;
                    case 4:
                        subMenu = false;
                        break;
                    default:
                        throw new IllegalArgumentException("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Menú mostrado al ingresar al departamento de procesos que permite realizar acciones de agregar, quitar de la cola
    // tareas y recorrerla. Al seleccionar la opción de agregar tareas, se muestran distintas tareas que son frecuentes
    // en la empresa.
    private static void menuProcesos(ColaPrioridad<Tarea> colaPrioridad) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n-PROCESOS-");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Atender Tarea más Prioritaria");
        System.out.println("3. Ver Cola de Prioridad");
        System.out.print("Opción: ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        if (opt == 1) {
            // Actividades frecuentes de procesos.
            System.out.print("\nLISTA DE TAREAS:\n1. Iniciar ciclo de inyección de molde\n2. Empaque y etiquetado de lote \n3. Preparar resina seca\n4. Otro\n5. Salir de este menú\n");
            int tarea = scanner.nextInt();
            scanner.nextLine();
            if (tarea < 1 || tarea > 5) {
                throw new IllegalArgumentException("Valor fuera del rango.");
            }
            switch (tarea) {
                case 1:
                    try {
                        System.out.print("Molde a inyectar: ");
                        String molde = scanner.nextLine();
                        if (molde.isBlank()) {
                            throw new IllegalArgumentException("Campo en blanco, intenta de nuevo.");
                        }
                        System.out.print("Nivel de Urgencia (1-10): ");
                        int urgencia = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Fecha Límite (YYYY-MM-DD): ");
                        String fecha = scanner.nextLine();
                        System.out.print("Tiempo Estimado (en horas): ");
                        int tiempo = scanner.nextInt();
                        scanner.nextLine();
                        colaPrioridad.push(new Tarea("Ciclo de inyección de molde " + molde, urgencia, fecha, tiempo), urgencia);
                        System.out.println("Tarea añadida de molde " + molde);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e){
                        System.out.println("Error, intentalo de nuevo.");
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Número de lote: ");
                        int lote = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Nivel de Urgencia (1-10): ");
                        int urgencia1 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Fecha Límite (YYYY-MM-DD): ");
                        String fecha1 = scanner.nextLine();
                        System.out.print("Tiempo Estimado (en horas): ");
                        int tiempo1 = scanner.nextInt();
                        scanner.nextLine();
                        colaPrioridad.push(new Tarea("Empaque y etiquetado de lote " + lote, urgencia1, fecha1, tiempo1), urgencia1);
                        System.out.println("Tarea añadida de lote " + lote);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e){
                        System.out.println("Error, intentalo de nuevo.");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Nivel de Urgencia (1-10): ");
                        int urgencia2 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Fecha Límite (YYYY-MM-DD): ");
                        String fecha2 = scanner.nextLine();
                        System.out.print("Tiempo Estimado (en horas): ");
                        int tiempo2 = scanner.nextInt();
                        scanner.nextLine();
                        colaPrioridad.push(new Tarea("Preparar resina seca", urgencia2, fecha2, tiempo2), urgencia2);
                        System.out.println("Tarea añadida");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e){
                        System.out.println("Error, intentalo de nuevo.");
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Descripción de la tarea: ");
                        String desc = scanner.nextLine();
                        System.out.print("Nivel de Urgencia (1-10): ");
                        int urgencia3 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Fecha Límite (YYYY-MM-DD): ");
                        String fecha3 = scanner.nextLine();
                        System.out.print("Tiempo Estimado (en horas): ");
                        int tiempo3 = scanner.nextInt();
                        scanner.nextLine();
                        colaPrioridad.push(new Tarea(desc, urgencia3, fecha3, tiempo3), urgencia3);
                        System.out.println("Tarea '" + desc + "' añadida con prioridad.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e){
                        System.out.println("Error, intentalo de nuevo.");
                    }
                    break;
                case 5:
                    System.out.println("Devolviéndote al menú anterior...");
                    break;
            }

        } else if (opt == 2) {
            if (colaPrioridad.size()!=0) {
                System.out.println("La siguiente tarea será atendida: " + colaPrioridad.peek());
                System.out.print("Introduce tu ID: ");
                int id = scanner.nextInt();
                if (arbolBinario.buscarEmpleado(id)!= null){
                    if (!arbolBinario.isEmpty() && Objects.equals(arbolBinario.buscarEmpleado(id).getDepartamento(), "Procesos")) {
                        Optional<Tarea> t = colaPrioridad.pop();
                        if (t.isPresent()) {
                            System.out.println("Atendiendo tarea prioritaria: " + t);
                        } else {
                            System.out.println("La cola de procesos está vacía.");
                        }
                    } else if (!Objects.equals(arbolBinario.buscarEmpleado(id).getDepartamento(), "Procesos")){
                        System.out.println("El empleado " + arbolBinario.buscarEmpleado(id).getNombre() + " no pertenece al departamento de procesos.");
                    }

                } else {
                    System.out.println("No hay empleado registrado con el ID ingresado.");
                }
            } else {
                System.out.println("No hay procesos por atender");
            }
        } else if (opt == 3) {
            System.out.println("\nCOLA DE PRIORIDAD ACTUAL");
            System.out.println(colaPrioridad);
            if(colaPrioridad.toString().equalsIgnoreCase("")) System.out.println("La cola está vacía.");
        }
    }

    // Menú mostrado al ingresar al departamento de mantenimiento que permite realizar acciones de reportar falla,
    // quitar de la pila fallas y recorrerla. Al seleccionar la opción de reportar falla, se muestran distintas fallas
    // que son frecuentes en la empresa.
    private static void menuMantenimiento() {
        try {
            System.out.println("\n-MANTENIMIENTO-");
            System.out.println("1. Reportar Falla");
            System.out.println("2. Atender Última Falla");
            System.out.println("3. Ver Fallas Pendientes");
            System.out.print("Opción: ");
            int opt = scanner.nextInt();
            scanner.nextLine();

            if (opt == 1) {
                // Lista de fallas frecuentes.
                System.out.print("\nLISTA DE TAREAS DE URGENCIA:\n1. Ajustar parámetros de temperatura\n2. Desobstaculizar máquina \n3. Reparar fuga en el sistema hidráulico\n4. Otro \n5. Salir de este menú\n");
                int tarea = scanner.nextInt();
                scanner.nextLine();
                if (tarea < 1 || tarea > 5) {
                    throw new IllegalArgumentException("Valor fuera del rango.");
                }
                switch (tarea) {
                    case 1:
                        System.out.print("Molde a revisar: ");
                        String molde = scanner.nextLine();
                        if (molde.isBlank()){
                            throw new IllegalArgumentException("Campo en blanco, intenta de nuevo.");
                        }
                        pila.push("Ajustar parámetros de temperatura en molde "+ molde);
                        System.out.println("Tarea añadida para mantenimiento");
                        break;
                    case 2:
                        System.out.print("Máquina obstruida: ");
                        String maquina = scanner.nextLine();
                        if (maquina.isBlank()){
                            throw new IllegalArgumentException("Campo en blanco, intenta de nuevo.");
                        }
                        pila.push("Desobstaculizar máquina " + maquina);
                        System.out.println("Máquina " + maquina+" será revisada");
                        break;
                    case 3:
                        System.out.print("Número de prensa en el que se encuentra la fuga: ");
                        int prensa = scanner.nextInt();
                        scanner.nextLine();
                        pila.push("Reparar fuga en el sistema hidráulico de prensa "+ prensa);
                        System.out.println("Se atenderá lo antes posible.");
                        break;
                    // Reportar un error personalizado a atender.
                    case 4:
                        System.out.print("Reporte: ");
                        String reporte = scanner.nextLine();
                        if (reporte.isBlank()){
                            throw new IllegalArgumentException("Campo en blanco, intenta de nuevo.");
                        }
                        pila.push(reporte);
                        System.out.println("Reporte de falla añadido a la Pila");
                        break;
                    case 5:
                        System.out.println("Devolviéndote al menú anterior...");
                        break;
                }
            } else if (opt == 2) {
                if (!pila.isEmpty()) {
                    System.out.println("La siguiente falla será atendida: " + pila.peek());
                    System.out.print("Introduce tu ID: ");
                    int id = scanner.nextInt();
                    if (arbolBinario.buscarEmpleado(id)!= null){
                        if (!arbolBinario.isEmpty() && Objects.equals(arbolBinario.buscarEmpleado(id).getDepartamento(), "Mantenimiento")) {
                            System.out.println("Atendiendo última falla reportada " + pila.peek());
                            pila.pop();
                        } else if (!Objects.equals(arbolBinario.buscarEmpleado(id).getDepartamento(), "Mantenimiento")){
                            System.out.println("El empleado " + arbolBinario.buscarEmpleado(id).getNombre() + " no pertenece al departamento de mantenimiento");
                        }
                    } else {
                        System.out.println("No hay empleado registrado con el ID ingresado.");
                    }
                } else {
                    System.out.println("No hay fallas por atender");
                }
            } else if (opt == 3) {
                System.out.println("\n-FALLAS PENDIENTES-");
                if(pila.isEmpty()) System.out.println("No hay fallas pendientes.");
                else {
                    pila.display();
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error, intenta de nuevo.");
        }
    }

    // Método para asignar tareas/fallas a los empleados dependiendo de sus departamentos registrandolo en un HashMap
    private static void asignarTarea () {
        try {
            System.out.println("\n-ASIGNACIÓN DE ACTIVIDADES-");

            // Verificación de Empleados.
            if (arbolBinario.isEmpty()) { // Usar un método que devuelva la lista para verificar si está vacío
                throw new IllegalArgumentException("No hay empleados para asignar.");
            }

            // Muestra todos los empleados.
            arbolBinario.inorden();

            System.out.print("ID de Empleado a asignar: ");
            int empId = scanner.nextInt();
            scanner.nextLine();

            Empleado empleado = arbolBinario.buscarEmpleado(empId);
            if (empleado == null) {
                throw new IllegalArgumentException("No existe el empleado que ingresaste. Intenta de nuevo.");
            }

            String empDpt = empleado.getDepartamento();

            // Lógica para Procesos.
            if (empDpt.equalsIgnoreCase("Procesos")) {
                if (!(colaPrioridad.size() == 0)) {
                    // Muestra las tareas disponibles
                    System.out.println("\nLista de Procesos");
                    System.out.println(colaPrioridad);
                    System.out.print("¿Qué tarea deseas asignarle a " + empleado.getNombre() + "?: ");
                    String tareaAsignar = scanner.nextLine();

                    // Se busca si la tarea existe en la cola.
                    Optional<Tarea> tareaExiste = colaPrioridad.buscarTareaPorDescripcion(tareaAsignar);

                    if (tareaExiste.isPresent()) {
                        // Se vincula la tarea al empleado en el HashMap.
                        String valor = empleado.getNombre() + " (ID: " + empleado.getID() + ")";
                        tareasAsignadas.put(tareaAsignar, valor);
                        System.out.println("Tarea '" + tareaAsignar + "' asignada a " + empleado.getNombre() + ".");
                    } else {
                        System.out.println("Error: La tarea '" + tareaAsignar + "' no se encontró en la lista de procesos pendientes.");
                    }
                } else {
                    System.out.println("No hay procesos que se puedan asignar.");
                }

                // Lógica para Mantenimiento.
            } else if (empDpt.equalsIgnoreCase("Mantenimiento")) {
                if (!pila.isEmpty()) {
                    // Muestra las fallas disponibles.
                    System.out.println("\n-Lista de Fallas-");
                    pila.display();
                    System.out.print("¿Qué falla deseas asignarle a " + empleado.getNombre() + "?: ");
                    String fallaAsignar = scanner.nextLine();

                    // Se busca si la falla existe en la pila.
                    boolean fallaExiste = pila.buscarFallaPorDescripcion(fallaAsignar);

                    if (fallaExiste) {
                        // Se vincula la falla al empleado en el HashMap.
                        String valor = empleado.getNombre() + " (ID: " + empleado.getID() + ")";
                        tareasAsignadas.put(fallaAsignar, valor);
                        System.out.println("Falla '" + fallaAsignar + "' asignada a " + empleado.getNombre() + ".");
                    } else {
                        System.out.println("Error: La falla '" + fallaAsignar + "' no se encontró en la lista de mantenimiento.");
                    }
                } else {
                    System.out.println("No hay fallas de mantenimiento que se puedan asignar.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Error de formato. Asegúrate de ingresar números para el ID.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }
    // Menú para mostrar las actividades realizadas en el menú en forma de reporte.
    private static void mostrarEstadisticas() {
        boolean subMenuEstadisticas = true;
        while (subMenuEstadisticas) {
            try {
                System.out.println("\n-ESTADÍSTICAS DE TRABAJO-");
                System.out.println("1. Ver todas las Estadísticas (D.V.)");
                System.out.println("2. Recorrido BFS del Grafo de Asignaciones");
                System.out.println("3. Volver al menú principal");
                System.out.print("Selecciona una opción: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        verTodasLasEstadisticas();
                        break;
                    case 2:
                        mostrarGrafoAsignacion();
                        break;
                    case 3:
                        subMenuEstadisticas = false;
                        break;
                    default:
                        throw new IllegalArgumentException("Opción no válida. Intente de 1 a 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Método para mostrar el tiempo total que tomarán las tareas, tareas asignadas y sus empleados además de los empleados
    // sin tareas asignadas.
    private static void verTodasLasEstadisticas() {
        System.out.println("\n-ESTADÍSTICAS DE TRABAJO AVANZADAS-");
        List<Tarea> todasLasTareas = obtenerTareasComoLista();

        // 1. Tiempo Total usando algoritmo de divide y vencerás.
        long tiempoTotal = calcularTiempoTotalDivideVenceras(todasLasTareas, 0, todasLasTareas.size() - 1);
        System.out.println("\n-- Carga y Prioridad --");
        System.out.println("Tiempo total estimado para TODAS las tareas (Divide y Vencerás): " + tiempoTotal + " horas.");

        Tarea tareaUrgente = todasLasTareas.isEmpty() ? null : todasLasTareas.get(0);
        System.out.println("Tarea a hacer primero (Cola de Prioridad): " + (tareaUrgente != null ? tareaUrgente.getDescripcion() : "N/A"));
        System.out.println("Total de tareas pendientes: " + todasLasTareas.size());

        // 2. Estado de Asignación.
        System.out.println("\n-- Estado de Asignación --");
        List<Empleado> todosLosEmpleados = arbolBinario.obtenerTodos();
        List<String> nombresAsignados = new ArrayList<>(tareasAsignadas.values());

        System.out.println("\nEmpleados sin Tarea Asignada (Búsqueda en Árbol y Hash):");
        boolean encontradoSinAsignar = false;
        for (Empleado emp : todosLosEmpleados) {
            if (!nombresAsignados.contains(emp.getNombre() + " (ID: " + emp.getID() + ")")) {
                System.out.println(" - " + emp.getNombre() + " (ID: " + emp.getID() + ")");
                encontradoSinAsignar = true;
            }
        }
        if (!encontradoSinAsignar) System.out.println("Todos los empleados registrados tienen tarea asignada.");

        System.out.println("\nTareas Asignadas (HashMap):");
        if (tareasAsignadas.isEmpty()) {
            System.out.println("No hay tareas asignadas aún.");
        } else {
            tareasAsignadas.forEach((tarea, empleado) -> System.out.println(" - Tarea: " + tarea + " -> Asignado a: " + empleado));
        }
    }

    // Método para crear grafos a partir de las tareas asignadas a empleados para después recorrerlo
    // y mostrar el análisis como la cantidad de tiempo y mostrar las tareas que han sido asignadas.
    private static void mostrarGrafoAsignacion() {
        if (tareasAsignadas.isEmpty()) {
            System.out.println("No hay tareas asignadas para construir el grafo.");
            return;
        }
        // Se crea el grafo a recorrer
        GrafoTareas grafo = new GrafoTareas(tareasAsignadas, colaPrioridad, arbolBinario);

        System.out.print("Ingresa el ID del empleado para analizar su carga de trabajo: ");
        try {
            int empId = scanner.nextInt();
            scanner.nextLine();

            // Se llama al método responsable de analizar la carga de trabajo del empleado
            grafo.analizarCargaDeTrabajo(empId);

        } catch (InputMismatchException e) {
            System.out.println("Error: El ID debe ser un número entero. Intenta de nuevo.");
            scanner.nextLine();
        }
    }

    // Método recursivo para calcular el tiempo total de horas que se toma el realizar las tareas ingresadas.
    // Utiliza el concepto de divide y vencerás dividiendo el problema.
    private static long calcularTiempoTotalDivideVenceras(List<Tarea> tareas, int inicio, int fin) {
        // Caso base: si la sublista tiene un solo elemento o está vacía.
        if (inicio > fin) {
            return 0;
        }
        if (inicio == fin) {
            return tareas.get(inicio).getTiempoEstimado();
        }

        // Se divide el problema.
        int medio = inicio + (fin - inicio) / 2;

        // Se resuelven los subproblemas.
        long tiempoParte1 = calcularTiempoTotalDivideVenceras(tareas, inicio, medio);
        long tiempoParte2 = calcularTiempoTotalDivideVenceras(tareas, medio + 1, fin);

        // Se combinan los resultados finales.
        return tiempoParte1 + tiempoParte2;
    }

   // Método que convierte las tareas ingresadas a la cola de prioridad en lista para mostrarlas.
    private static List<Tarea> obtenerTareasComoLista() {
        List<Tarea> listaDeTareas = new ArrayList<>();
        ColaPrioridad<Tarea> tempCola = new ColaPrioridad<>();

        // Se extraen todos los elementos de la cola original a una lista y a una cola temporal.
        while (colaPrioridad.size() > 0) {
            Optional<Tarea> tareaOpt = colaPrioridad.pop();
            if (tareaOpt.isPresent()) {
                Tarea tarea = tareaOpt.get();
                listaDeTareas.add(tarea);
                tempCola.push(tarea, tarea.getUrgencia());
            }
        }

        // Se devuelven los elementos a la cola original en el mismo orden.
        while (tempCola.size() > 0) {
            Optional<Tarea> tareaOpt = tempCola.pop();
            if (tareaOpt.isPresent()) {
                Tarea tarea = tareaOpt.get();
                colaPrioridad.push(tarea, tarea.getUrgencia());
            }
        }

        return listaDeTareas;
    }
}
