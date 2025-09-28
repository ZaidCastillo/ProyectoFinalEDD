// Clase para instanciar las tareas como nodos e ingresarlos a la cola de prioridades
public class NodoPrioridad<Tarea> {
    // Atributos que hacen referencia a las tareas (datos que albergan los nodos), la prioridad que se
    //establece en la cola de prioridad y otro nodo para ser usado como puntero.
    private Tarea data;
    private int prioridad;
    private NodoPrioridad<Tarea> sig;

    // Constructor que establece todos los atributos desde que se instancía.
    public NodoPrioridad(Tarea data, int prioridad, NodoPrioridad<Tarea> sig) {
        this.data = data;
        this.prioridad = prioridad;
        this.sig = sig;
    }

    // Métodos getters y setters para mostrar la información requerida solamente y establecer los punteros.
    public NodoPrioridad<Tarea> getSig() {
        return sig;
    }
    public void setSig(NodoPrioridad<Tarea> sig) {
        this.sig = sig;
    }
    public Tarea getData() {
        return data;
    }
    public int getPrioridad() {
        return prioridad;
    }
}