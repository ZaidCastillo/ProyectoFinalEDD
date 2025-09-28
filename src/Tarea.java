// Clase para representar las actividades a registrar en el departamento de procesos
public class Tarea {
    // Descripción del proceso, urgencia en escala del 1 al 10, fecha límite para realizarse y tiempo
    // aproximado que toma el llevarlo a cabo.
    String descripcion;
    int urgencia; // 1-10 (10 es máximo)
    String fechaLimite;
    int tiempoEstimado; // Tiempo en horas

    // Constructor que obliga a inicializar todos los atributos de clase.
    public Tarea(String desc, int urgencia, String date, int time) {
        this.descripcion = desc;
        this.urgencia = urgencia;
        this.fechaLimite = date;
        this.tiempoEstimado = time;
    }

    // Solamente se incluyen los getters debido a que todos los atributos se especifican desde el constructor.
    public int getUrgencia() { return urgencia; }
    public String getFechaLimite() { return fechaLimite; }
    public String getDescripcion() { return descripcion; }
    public int getTiempoEstimado() { return tiempoEstimado; }

    // Método toString para mostrar el total de lo que almacena la clase
    @Override
    public String toString() {
        return "[Urgencia: " + urgencia + " | " + fechaLimite + " | " + tiempoEstimado + " hrs] " + descripcion;
    }


}