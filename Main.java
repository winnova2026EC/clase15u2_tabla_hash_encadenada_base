
public class Main {
    // TODO 5: Pruebas de insercion, busqueda, actualizacion,
    // eliminacion y colisiones.
    public static void main(String[] args) {

        TablaHashEncadenada directorio = new TablaHashEncadenada(5);

        System.out.println("=== PRUEBAS DE TABLA HASH ===");

        // Insertar elementos
        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");
        directorio.insertar("E2", "Elena Ruiz");

        System.out.println("\n--- Tabla con colisiones ---");
        directorio.mostrarTabla();

        // Buscar elementos
        System.out.println("\n--- Pruebas de busqueda ---");
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));
        System.out.println("Buscar X9: " + directorio.buscar("X9"));

        // Actualizar un elemento existente
        directorio.insertar("A1", "Ana Maria Torres");
        System.out.println("\nA1 actualizado: " + directorio.buscar("A1"));

        // Eliminar un elemento
        System.out.println("\nEliminar B0: " + directorio.eliminar("B0"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        // Estado final
        System.out.println("\n--- Estado final de la tabla ---");
        directorio.mostrarTabla();
    }
}
