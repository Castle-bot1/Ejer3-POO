import java.util.List;
import java.util.Scanner;

public class GimnasioVista {
    private Scanner scanner;
    
    // Constructor
    public GimnasioVista() {
        this.scanner = new Scanner(System.in);
    }
    
    // Método para mostrar el menú principal
    public int mostrarMenuPrincipal() {
        System.out.println("\n*** Bienvenido al Sistema de Gestion del Gimnasio ***");
        System.out.println("1. Registrar nueva persona");
        System.out.println("2. Registrar nuevo entrenador");
        System.out.println("3. Registrar nueva rutina");
        System.out.println("4. Ver reporte general");
        System.out.println("5. Cargar datos desde CSV");
        System.out.println("6. Listar personas");
        System.out.println("7. Listar entrenadores");
        System.out.println("8. Listar rutinas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
        
        return scanner.nextInt();
    }
    
    // Método para solicitar datos de una nueva persona
    public String[] solicitarDatosPersona() {
        scanner.nextLine(); 
        System.out.print("Ingrese el nombre de la persona: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el tipo de membresía: ");
        String tipoMembresia = scanner.nextLine();
        
        return new String[]{nombre, tipoMembresia};
    }
    
    // Método para solicitar datos de un nuevo entrenador
    public String[] solicitarDatosEntrenador() {
        scanner.nextLine(); 
        System.out.print("Ingrese el nombre del entrenador: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la especialidad del entrenador: ");
        String especialidad = scanner.nextLine();
        
        return new String[]{nombre, especialidad};
    }
    
    // Método para solicitar datos de una nueva rutina
    public String[] solicitarDatosRutina() {
        scanner.nextLine(); 
        System.out.print("Ingrese el nombre de la rutina: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la descripción de la rutina: ");
        String descripcion = scanner.nextLine();
        
        return new String[]{nombre, descripcion};
    }
    
    // Método para solicitar nombre de archivo CSV
    public String solicitarNombreArchivo() {
        scanner.nextLine(); 
        System.out.print("Ingrese el nombre del archivo CSV exactamente como esta escrito y agregar .csv al final del nombre del archivo: ");
        return scanner.nextLine();
    }
    
    // Método para mostrar mensajes al usuario
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    // Método para mostrar lista de personas
    public void mostrarPersonas(List<Persona> personas) {
        System.out.println("\n*** LISTA DE PERSONAS INSCRITAS ***");
        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }
        
        for (int i = 0; i < personas.size(); i++) {
            Persona persona = personas.get(i);
            System.out.println((i + 1) + ". " + persona.getNombre() + 
                             " - Membresía: " + persona.getTipoMembresia() + 
                             " - Activa: " + (persona.isActiva() ? "Sí" : "No"));
        }
    }
    
    // Método para mostrar lista de entrenadores
    public void mostrarEntrenadores(List<Entrenador> entrenadores) {
        System.out.println("\n*** LISTA DE ENTRENADORES ***");
        if (entrenadores.isEmpty()) {
            System.out.println("No hay entrenadores registrados.");
            return;
        }
        
        for (int i = 0; i < entrenadores.size(); i++) {
            Entrenador entrenador = entrenadores.get(i);
            System.out.println((i + 1) + ". " + entrenador.getNombre() + 
                             " - Especialidad: " + entrenador.getEspecialidad() + 
                             " - Alumnos: " + entrenador.getAlumnosAsignados());
        }
    }
    
    // Método para mostrar lista de rutinas
    public void mostrarRutinas(List<Rutina> rutinas) {
        System.out.println("\n*** LISTA DE RUTINAS ***");
        if (rutinas.isEmpty()) {
            System.out.println("No hay rutinas registradas.");
            return;
        }
        
        for (int i = 0; i < rutinas.size(); i++) {
            Rutina rutina = rutinas.get(i);
            System.out.println((i + 1) + ". " + rutina.getNombre() + 
                             " - " + rutina.getDescripcion() + 
                             " - Participantes: " + rutina.getParticipantes() + 
                             " - Activa: " + (rutina.isActiva() ? "Sí" : "No"));
        }
    }
    
    // Método para mostrar reporte
    public void mostrarReporte(String reporte) {
        System.out.println("\n" + reporte);
    }
    
    // Método para cerrar el scanner
    public void cerrar() {
        scanner.close();
    }
}