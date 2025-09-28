import java.util.Optional;
// Clase para simular una cola basada en prioridad dada.
public class ColaPrioridad<T extends Tarea> {
    // Las tareas a ingresar se convierten en nodos de tipo tarea.
    private NodoPrioridad<Tarea> inicio;
    private NodoPrioridad<Tarea> fin;
    private int numElementos;

    // Constructor para inicializar la cola sin datos predefinidos.
    public ColaPrioridad() {
        this.inicio = null;
        this.fin = null;
        this.numElementos = 0;
    }

    // Método para insertar una tarea que convierte en nodo y organiza dentro de su estructura.
    public void push(Tarea data, int prioridad) {
        NodoPrioridad<Tarea> nodo = new NodoPrioridad<>(data, prioridad, null);

        if (inicio == null) {
            inicio = nodo;
            fin = nodo;
        } else {
            NodoPrioridad<Tarea> aux = inicio;
            if (aux.getPrioridad() < prioridad) {
                inicio = nodo;
                inicio.setSig(aux);
            } else {
                NodoPrioridad<Tarea> penultimoElemento = null;

                while (aux != null && aux.getPrioridad() >= prioridad) {
                    penultimoElemento = aux;
                    aux = aux.getSig();
                }
                penultimoElemento.setSig(nodo);
                nodo.setSig(aux);
            }

        }
        this.numElementos++;
    }

    // Método que elimina la tarea que tiene mayor prioridad.
    public Optional<Tarea> pop(){
        Optional<Tarea> item = Optional.empty();

        if (this.numElementos > 0) {
            item = Optional.of(inicio.getData());
            this.numElementos--;

            inicio = inicio.getSig();
        }
        return item;
    }

    // Método alterno a isEmpty que se usa para conocer la cantidad de empleados y para checar si está vacía la cola.
    public int size() {
        return this.numElementos;
    }

    // Regresa la tarea por atender.
    public Optional<Tarea> peek() {
        if (this.inicio != null) {
            return Optional.of(this.inicio.getData());
        } else {
            return Optional.empty();
        }
    }

    // Establece un toString para mostrar las tareas insertadas.
    public String toString() {
        StringBuilder sb = new StringBuilder();
        NodoPrioridad<Tarea> aux = inicio;

        while (aux != null) {
            sb.append(aux.getData()+ ", Prioridad: " + aux.getPrioridad() + "\n");
            aux = aux.getSig();
        }
        return sb.toString();
    }

    // Método para realizar una busqueda basada en la descripción dada.
    public Optional<Tarea> buscarTareaPorDescripcion(String descripcion) {
        NodoPrioridad<Tarea> nodoActual = inicio;
        while (nodoActual != null) {
            if (nodoActual.getData() != null) {
                Tarea tarea = nodoActual.getData();
                if (tarea.getDescripcion().equals(descripcion)) {
                    return Optional.of(tarea);
                }
            }
            nodoActual = nodoActual.getSig();
        }
        return Optional.empty();
    }
}