public class NodoPrioridad<Tarea> {

    private Tarea data;
    private int prioridad;
    private NodoPrioridad<Tarea> sig;

    public NodoPrioridad(Tarea data, NodoPrioridad<Tarea> sig) {
        this.sig = sig;
        this.data = data;
    }

    public NodoPrioridad(Tarea data, int prioridad, NodoPrioridad<Tarea> sig) {
        this.data = data;
        this.prioridad = prioridad;
        this.sig = sig;
    }

    public NodoPrioridad<Tarea> getSig() {
        return sig;
    }

    public void setSig(NodoPrioridad<Tarea> sig) {
        this.sig = sig;
    }

    public Tarea getData() {
        return data;
    }

    public void setData(Tarea data) {
        this.data = data;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

}