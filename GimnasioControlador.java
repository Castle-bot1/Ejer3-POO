import java.io.IOException;

public class GimnasioControlador {
    private GimnasioModelo modelo;
    private GimnasioVista vista;
    
    // Constructor
    public GimnasioControlador(GimnasioModelo modelo, GimnasioVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    // Método principal para ejecutar la aplicación
    public void ejecutar() {
        boolean continuar = true;
        
        // Cargar datos iniciales de ejemplo
        cargarDatosEjemplo();
        
        
        for (int i = 0; continuar; i++) {
            int opcion = vista.mostrarMenuPrincipal();
            continuar = procesarOpcion(opcion);
        }
        
        vista.cerrar();
    }
    
    // Método para procesar la opción seleccionada por el usuario
    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarPersona();
                return true;
            case 2:
                registrarEntrenador();
                return true;
            case 3:
                registrarRutina();
                return true;
            case 4:
                mostrarReporte();
                return true;
            case 5:
                cargarDesdeCsv();
                return true;
            case 6:
                listarPersonas();
                return true;
            case 7:
                listarEntrenadores();
                return true;
            case 8:
                listarRutinas();
                return true;
            case 0:
                vista.mostrarMensaje("¡Gracias por usar el sistema de gestión del gimnasio!");
                return false;
            default:
                vista.mostrarMensaje("Opción no válida. Por favor, intente nuevamente.");
                return true;
        }
    }
    
    // Método para registrar una nueva persona
    private void registrarPersona() {
        String[] datos = vista.solicitarDatosPersona();
        Persona nuevaPersona = new Persona(datos[0], datos[1]);
        modelo.agregarPersona(nuevaPersona);
        
        // Asignar automáticamente al entrenador con menos alumnos
        Entrenador entrenadorAsignado = modelo.getEntrenadorConMenosAlumnos();
        if (entrenadorAsignado != null) {
            entrenadorAsignado.incrementarAlumnos();
            vista.mostrarMensaje("Persona registrada exitosamente y asignada al entrenador: " + 
                               entrenadorAsignado.getNombre());
        } else {
            vista.mostrarMensaje("Persona registrada exitosamente. No hay entrenadores disponibles.");
        }
    }
    
    // Método para registrar un nuevo entrenador
    private void registrarEntrenador() {
        String[] datos = vista.solicitarDatosEntrenador();
        Entrenador nuevoEntrenador = new Entrenador(datos[0], datos[1]);
        modelo.agregarEntrenador(nuevoEntrenador);
        vista.mostrarMensaje("Entrenador registrado exitosamente.");
    }
    
    // Método para registrar una nueva rutina
    private void registrarRutina() {
        String[] datos = vista.solicitarDatosRutina();
        Rutina nuevaRutina = new Rutina(datos[0], datos[1]);
        modelo.agregarRutina(nuevaRutina);
        vista.mostrarMensaje("Rutina registrada exitosamente.");
    }
    
    // Método para mostrar el reporte general
    private void mostrarReporte() {
        String reporte = modelo.generarReporte();
        vista.mostrarReporte(reporte);
    }
    
    // Método para cargar datos desde CSV
    private void cargarDesdeCsv() {
        String nombreArchivo = vista.solicitarNombreArchivo();
        try {
            modelo.cargarDatosDesdeCSV(nombreArchivo);
            vista.mostrarMensaje("Datos cargados exitosamente desde el archivo CSV.");
        } catch (IOException e) {
            vista.mostrarMensaje("Error al cargar el archivo: " + e.getMessage());
        }
    }
    
    // Método para listar personas
    private void listarPersonas() {
        vista.mostrarPersonas(modelo.getPersonas());
    }
    
    // Método para listar entrenadores
    private void listarEntrenadores() {
        vista.mostrarEntrenadores(modelo.getEntrenadores());
    }
    
    // Método para listar rutinas
    private void listarRutinas() {
        vista.mostrarRutinas(modelo.getRutinas());
    }
    
    // Método para cargar datos de ejemplo
    private void cargarDatosEjemplo() {
        // Agregar algunos entrenadores de ejemplo
        modelo.agregarEntrenador(new Entrenador("Carlos Mendoza", "Fuerza"));
        modelo.agregarEntrenador(new Entrenador("Ana López", "Cardio"));
        modelo.agregarEntrenador(new Entrenador("José García", "Funcional"));
        
        // Agregar algunas rutinas de ejemplo
        Rutina rutina1 = new Rutina("CrossFit Matutino", "Entrenamiento funcional de alta intensidad");
        rutina1.setParticipantes(15);
        modelo.agregarRutina(rutina1);
        
        Rutina rutina2 = new Rutina("Yoga Vespertino", "Clase de yoga para relajación y flexibilidad");
        rutina2.setParticipantes(8);
        modelo.agregarRutina(rutina2);
        
        Rutina rutina3 = new Rutina("Spinning", "Ciclismo indoor con música energética");
        rutina3.setParticipantes(12);
        modelo.agregarRutina(rutina3);
        
        // Agregar algunas personas de ejemplo
        modelo.agregarPersona(new Persona("María Rodríguez", "Premium"));
        modelo.agregarPersona(new Persona("Pedro Martínez", "Básica"));
        modelo.agregarPersona(new Persona("Laura Fernández", "VIP"));
        
        // Asignar alumnos a entrenadores
        modelo.getEntrenadores().get(0).setAlumnosAsignados(5);
        modelo.getEntrenadores().get(1).setAlumnosAsignados(3);
        modelo.getEntrenadores().get(2).setAlumnosAsignados(4);
    }
}