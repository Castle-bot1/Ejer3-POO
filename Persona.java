public class Persona {
    private String nombre;
    private String tipoMembresia;
    private boolean activa;
    
    // Constructor
    public Persona(String nombre, String tipoMembresia) {
        this.nombre = nombre;
        this.tipoMembresia = tipoMembresia;
        this.activa = true; // Por defecto, una persona recién inscrita está activa
    }
    
    
    public String getNombre() {
        return nombre;
    }
    
    public String getTipoMembresia() {
        return tipoMembresia;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setTipoMembresia(String tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", tipoMembresia='" + tipoMembresia + '\'' +
                ", activa=" + activa +
                '}';
    }
}