public class Main {
    // TODO5
    public static void main(String[] args) {
        TablaHashEncadenada directorio = new TablaHashEncadenada(5);

        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");

        directorio.mostrarTabla();
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        directorio.insertar("D0", "Diego Mora");
        directorio.insertar("E2", "Elena Ruiz");
        directorio.insertar("A1", "Ana Maria Torres");
        boolean eliminado = directorio.eliminar("B0");

        System.out.println("\nEliminar B0: " + eliminado);
        System.out.println("Buscar A1 actualizado: " + directorio.buscar("A1"));
        System.out.println("Buscar B0 tras eliminar: " + directorio.buscar("B0"));
        System.out.println("\n--- Tabla final ---");
        directorio.mostrarTabla();

    }
}
