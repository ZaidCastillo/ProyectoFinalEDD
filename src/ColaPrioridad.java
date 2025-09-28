import java.util.Optional;

public class ColaPrioridad<T extends Tarea> {

    private NodoPrioridad<Tarea> inicio;
    private NodoPrioridad<Tarea> fin;
    private int numElementos;

    public ColaPrioridad() {
        this.inicio = null;
        this.fin = null;
        this.numElementos = 0;
    }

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

    public Optional<Tarea> pop(){
        Optional<Tarea> item = Optional.empty();

        if (this.numElementos > 0) {
            item = Optional.of(inicio.getData());
            this.numElementos--;

            inicio = inicio.getSig();
        }
        return item;
    }

    public boolean hasNext() {
        boolean next = false;
        if (inicio != null) {
            next = true;
        }
        return next;
    }

    public int size() {
        return this.numElementos;
    }

    public Optional<Tarea> peek() {
        if (this.inicio != null) {
            return Optional.of(this.inicio.getData());
        } else {
            return Optional.empty();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        NodoPrioridad<Tarea> aux = inicio;

        while (aux != null) {
            sb.append(aux.getData()+ ", Prioridad: " + aux.getPrioridad() + "\n");
            aux = aux.getSig();
        }
        return sb.toString();
    }

    public Optional<Tarea> buscarTareaPorDescripcion(String descripcion) {
        NodoPrioridad<Tarea> nodoActual = inicio;
        while (nodoActual != null) {
            // Check if the Tarea has a getDescripcion method
            if (nodoActual.getData() instanceof Tarea) {
                Tarea tarea = nodoActual.getData();
                // This assumes the Tarea class has a getDescripcion method
                if (tarea.getDescripcion().equals(descripcion)) {
                    return Optional.of(tarea);
                }
            }
            nodoActual = nodoActual.getSig();
        }
        return Optional.empty();
    }
}