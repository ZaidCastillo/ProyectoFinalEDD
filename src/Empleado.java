// Clase para instanciar empleados con sus respectivos atributos.
public class Empleado implements Comparable<Empleado> {
    // Atributo de identificación del empleado.
    private int ID;
    // Atributos de nombre completo y departamento del empleado.
    private String nombre;
    private String departamento;

    // Constructor para siempre contar con ambos atributos.
    public Empleado(int ID, String nombre, String departamento) {
        this.ID = ID;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    // Constructor usado solamente al momento de buscar/eliminar algún empleado.
    public Empleado(int ID) {
        this.ID = ID;
    }

    // Getters y setters para los atributos.
    public int getID() {
        return ID;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDepartamento() {
        return departamento;
    }

    // Metodo para comparar los IDs de los Empleados que se instancien.
    @Override
    public int compareTo(Empleado o) {
        if (this.ID > o.getID()) {
            return 1;
        } else if (this.ID < o.getID()) {
            return -1;
        }
        return 0;
    }

    // Método para mostrar los atributos del empleado en String.
    @Override
    public String toString() { return nombre + " (" + departamento + ")"; }
}