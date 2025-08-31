public class Entrenador {
    private String nombre;
    private String especialidad;
    private int alumnosAsignados;

    public Entrenador(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.alumnosAsignados = 0;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }

    public int getAlumnosAsignados(){
        return alumnosAsignados;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setAlumnosAsignados(int alumnosAsignados) {
        this.alumnosAsignados = alumnosAsignados;
    }

    // Método para incrementar alumnos asignados
    public void incrementarAlumnos() {
        this.alumnosAsignados++;
    }
    
    // Método para decrementar alumnos asignados
    public void decrementarAlumnos() {
        if (this.alumnosAsignados > 0) {
            this.alumnosAsignados--;
        }
    }


    @Override
    public String toString() {
        return "Entrenador{" +
                "nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", alumnosAsignados=" + alumnosAsignados +
                '}';
    }
}
