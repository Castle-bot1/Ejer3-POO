// Importar las clases necesarias
import java.util.ArrayList; //Para arreglos dinámicos
import java.util.List; //Para listas
import java.io.BufferedReader; //Investigue y ayuda para leer texto de un flujo de datos, esto permite leer archivos linea por linea
import java.io.FileReader; //Investigue y ayuda para abrrir un archivo de texto y lo convierte en un flujo de caracteres, este se combina con BufferedReader para mayor eficiencia
import java.io.IOException; //Para errores

public class GimnasioModelo {
    private List<Persona> personas;
    private List<Entrenador> entrenadores;
    private List<Rutina> rutinas;
    
    // Constructor
    public GimnasioModelo() {
        this.personas = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }
    
    // Métodos para gestionar personas
    public void agregarPersona(Persona persona) {
        personas.add(persona);
    }
    
    public List<Persona> getPersonas() {
        return new ArrayList<>(personas); // Retorna una copia para proteger la lista original
    }
    
    public int getTotalPersonas() {
        return personas.size();
    }
    
    // Métodos para gestionar entrenadores
    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }
    
    public List<Entrenador> getEntrenadores() {
        return new ArrayList<>(entrenadores);
    }
    
    public int getTotalEntrenadores() {
        return entrenadores.size();
    }
    
    // Método para encontrar el entrenador con menos alumnos
    public Entrenador getEntrenadorConMenosAlumnos() {
        if (entrenadores.isEmpty()) {
            return null;
        }
        
        Entrenador entrenadorConMenos = entrenadores.get(0);
        for (Entrenador entrenador : entrenadores) {
            if (entrenador.getAlumnosAsignados() < entrenadorConMenos.getAlumnosAsignados()) {
                entrenadorConMenos = entrenador;
            }
        }
        return entrenadorConMenos;
    }
    
    // Métodos para gestionar rutinas
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }
    
    public List<Rutina> getRutinas() {
        return new ArrayList<>(rutinas);
    }
    
    public int getTotalRutinas() {
        return rutinas.size();
    }
    
    // Método para obtener rutinas activas
    public List<Rutina> getRutinasActivas() {
        List<Rutina> rutinasActivas = new ArrayList<>();
        for (Rutina rutina : rutinas) {
            if (rutina.isActiva()) {
                rutinasActivas.add(rutina);
            }
        }
        return rutinasActivas;
    }
    
    // Método para encontrar la rutina con más participantes
    public Rutina getRutinaConMasParticipantes() {
        if (rutinas.isEmpty()) {
            return null;
        }
        
        Rutina rutinaConMas = rutinas.get(0);
        for (Rutina rutina : rutinas) {
            if (rutina.getParticipantes() > rutinaConMas.getParticipantes()) {
                rutinaConMas = rutina;
            }
        }
        return rutinaConMas;
    }
    
    // Método para cargar datos desde archivo CSV 
    public void cargarDatosDesdeCSV(String nombreArchivo) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo));
        String linea;
        
        // Leer la primera línea (encabezados)
        reader.readLine();
        
        for (int i = 0; (linea = reader.readLine()) != null; i++) {
            String[] datos = linea.split(",");
            if (datos.length >= 2) {
                // Asumiendo formato: nombre,tipo_membresia
                Persona persona = new Persona(datos[0].trim(), datos[1].trim());
                agregarPersona(persona);
            }
        }
        
        reader.close();
    }
    
    // Método para generar reporte general
    public String generarReporte() {
        StringBuilder reporte = new StringBuilder();
        reporte.append("*** REPORTE GENERAL DEL GIMNASIO ***\n");
        reporte.append("Total de personas inscritas: ").append(getTotalPersonas()).append("\n");
        reporte.append("Total de entrenadores: ").append(getTotalEntrenadores()).append("\n");
        reporte.append("Total de rutinas: ").append(getTotalRutinas()).append("\n");
        
        if (!entrenadores.isEmpty()) {
            Entrenador entrenadorConMenos = getEntrenadorConMenosAlumnos();
            reporte.append("Entrenador con menos alumnos: ").append(entrenadorConMenos.getNombre())
                    .append(" (").append(entrenadorConMenos.getAlumnosAsignados()).append(" alumnos)\n");
        }
        
        if (!rutinas.isEmpty()) {
            Rutina rutinaConMas = getRutinaConMasParticipantes();
            reporte.append("Rutina con más participantes: ").append(rutinaConMas.getNombre())
                    .append(" (").append(rutinaConMas.getParticipantes()).append(" participantes)\n");
        }
        
        reporte.append("Rutinas activas: ").append(getRutinasActivas().size()).append("\n");
        
        return reporte.toString();
    }
}