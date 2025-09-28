public class Tarea {
    String descripcion;
    int urgencia; // 1-10 (10 es máximo)
    String fechaLimite;
    int tiempoEstimado; // Tiempo en horas

    public Tarea(String desc, int urgencia, String date, int time) {
        this.descripcion = desc;
        this.urgencia = urgencia;
        this.fechaLimite = date;
        this.tiempoEstimado = time;
    }

    public int getUrgencia() { return urgencia; }
    public String getFechaLimite() { return fechaLimite; }
    public String getDescripcion() { return descripcion; }
    public int getTiempoEstimado() { return tiempoEstimado; }

    @Override
    public String toString() {
        return "[Urgencia: " + urgencia + " | " + fechaLimite + " | " + tiempoEstimado + " hrs] " + descripcion;
    }


}