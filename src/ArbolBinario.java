import java.util.ArrayList;
import java.util.List;

public class ArbolBinario {
    Nodo raiz = null;
    private int numElementos = 0;

    // Constructor para inicializar un árbol desde cero
    public ArbolBinario() {
    }

    // Método para insertar Empleados al árbol dependiendo de la organización (tomando en cuenta el ID del empleado)
    public void insertarElemento(Empleado empleado) {
        Nodo nuevoNodo = new Nodo(empleado);
        if (this.raiz == null) {
            this.raiz = nuevoNodo;
            System.out.println("Se puso la raíz como: " + empleado);
        } else {
            Nodo temp = raiz;
            while (temp != null) {
                if (temp.getHijoDerecho() == null && temp.getHijoIzquierdo() == null) {
                    if (empleado.compareTo(temp.getEmpleado()) == 1) {
                        System.out.println(empleado + " insertado como hijo derecho de: " + temp);
                        temp.setHijoDerecho(nuevoNodo);
                        temp = null;
                    } else {
                        System.out.println(empleado + " insertado como hijo izquierdo de: " + temp);
                        temp.setHijoIzquierdo(nuevoNodo);
                        temp = null;
                    }
                } else if (empleado.compareTo(temp.getEmpleado()) == 1 && temp.getHijoDerecho() == null) {
                    System.out.println(empleado + " insertado como hijo derecho de: " + temp);
                    temp.setHijoDerecho(nuevoNodo);
                    temp = null;
                } else if (empleado.compareTo(temp.getEmpleado()) == -1 && temp.getHijoIzquierdo() == null) {
                    System.out.println(empleado + " insertado como hijo izquierdo de: " + temp);
                    temp.setHijoIzquierdo(nuevoNodo);
                    temp = null;
                } else {
                    if (empleado.compareTo(temp.getEmpleado()) == 1) {
                        temp = temp.getHijoDerecho();
                    } else if (empleado.compareTo(temp.getEmpleado()) == -1) {
                        temp = temp.getHijoIzquierdo();
                    }
                }
            }
        }
        numElementos++;
    }

    // Metodo para verificar que el árbol no este vacío
    public boolean isEmpty() {
        return this.raiz == null;
    }

    // Método para buscar un Empleado en el árbol, en caso de que no exista devuelve null
    public Empleado buscarEmpleado(int id) {
        return buscar(this.raiz, id);
    }

    private Empleado buscar(Nodo actual, int id) {
        if (actual == null) return null;
        if (id == actual.getEmpleado().getID()) return actual.getEmpleado();
        if (id < actual.getEmpleado().getID()) {
            return buscar(actual.getHijoIzquierdo(), id);
        } else {
            return buscar(actual.getHijoDerecho(), id);
        }
    }

    // Método para recorrer el árbol en orden y mostrar los Empleados
    public void inorden() {
        inordenRecorrer(this.raiz);
    }

    private void inordenRecorrer(Nodo nodo) {
        if (nodo != null) {
            inordenRecorrer(nodo.getHijoIzquierdo());
            System.out.println("Empleado: " + nodo.getEmpleado().getNombre() + " (ID: " + nodo.getEmpleado().getID() + ")");
            inordenRecorrer(nodo.getHijoDerecho());
        }
    }

    // Método para eliminar un elemento
    public void eliminar(Empleado empleado) {
        raiz = eliminarElemento(raiz, empleado);
        numElementos--;
    }

    private Nodo eliminarElemento(Nodo actual, Empleado empleado) {
        if (actual == null) return null;
        int cmp = empleado.compareTo(actual.getEmpleado());
        if (cmp < 0) {
            actual.setHijoIzquierdo(eliminarElemento(actual.getHijoIzquierdo(), empleado));
        } else if (cmp > 0) {
            actual.setHijoDerecho(eliminarElemento(actual.getHijoDerecho(), empleado));
        } else {
            // Caso 1: sin hijos
            if (actual.getHijoIzquierdo() == null && actual.getHijoDerecho() == null) {
                return null;
            }
            // Caso 2: una hoja
            if (actual.getHijoIzquierdo() == null) {
                return actual.getHijoDerecho();
            } else if (actual.getHijoDerecho() == null) {
                return actual.getHijoIzquierdo();
            }
            // Caso 3: dos hojas
            Nodo sucesor = encontrarMin(actual.getHijoDerecho());
            actual.setEmpleado(sucesor.getEmpleado());
            actual.setHijoDerecho(eliminarElemento(actual.getHijoDerecho(), sucesor.getEmpleado()));
        }
        return actual;
    }

    private Nodo encontrarMin(Nodo nodo) {
        while (nodo.getHijoIzquierdo() != null) {
            nodo = nodo.getHijoIzquierdo();
        }
        return nodo;
    }

    // Método para indicar el número de Empleados añadidos al árbol
    public int size() {
        return this.numElementos;
    }

    /**
     * Obtiene una lista con todos los empleados del árbol binario.
     *
     * @return Una lista de objetos Empleado.
     */
    public List<Empleado> obtenerTodos() {
        List<Empleado> empleados = new ArrayList<>();
        obtenerTodosRec(raiz, empleados);
        return empleados;
    }

    /**
     * Método auxiliar recursivo para recorrer el árbol y añadir empleados a la lista.
     *
     * @param nodo El nodo actual en el recorrido.
     * @param lista La lista donde se guardarán los empleados.
     */
    private void obtenerTodosRec(Nodo nodo, List<Empleado> lista) {
        if (nodo != null) {
            obtenerTodosRec(nodo.getHijoIzquierdo(), lista);
            lista.add(nodo.getEmpleado());
            obtenerTodosRec(nodo.getHijoDerecho(), lista);
        }
    }
}