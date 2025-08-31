public class Rutina {
    private String nombre;
    private String descripcion;
    private int participantes;
    private boolean activa;
    
    // Constructor
    public Rutina(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.participantes = 0;
        this.activa = true;
    }
    
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getParticipantes() {
        return participantes;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public void setParticipantes(int participantes) {
        this.participantes = participantes;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    // Método para incrementar participantes
    public void incrementarParticipantes() {
        this.participantes++;
    }
    
    // Método para decrementar participantes
    public void decrementarParticipantes() {
        if (this.participantes > 0) {
            this.participantes--;
        }
    }
    
    @Override
    public String toString() {
        return "Rutina{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", participantes=" + participantes +
                ", activa=" + activa +
                '}';
    }
}