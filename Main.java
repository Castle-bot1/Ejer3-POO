/**
 * Autor: Diego Castillo
 * Programación Orientada a Objetos
 * Ejercicio 3
 */
public class Main{
    
    /**
     * Método main - Punto de entrada de la aplicación
     * Inicializa el modelo, vista y controlador, y ejecuta la aplicación
     */
    public static void main(String[] args) {

        try {
            // Crear instancias del modelo, vista y controlador
            GimnasioModelo modelo = new GimnasioModelo();
            GimnasioVista vista = new GimnasioVista();
            GimnasioControlador controlador = new GimnasioControlador(modelo, vista);
            
            // Ejecutar la aplicación
            controlador.ejecutar();
            
        } catch (Exception e) {
            // Manejo de errores generales
            System.err.println("Error durante la ejecución del sistema: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Mensaje de despedida
        System.out.println("==================================================");
        System.out.println("Sistema finalizado correctamente.");
    }
}