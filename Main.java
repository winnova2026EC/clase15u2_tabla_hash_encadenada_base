public class Main {
    public static void main(String[] args) {
        TablaHashEncadenada directorio = new TablaHashEncadenada(5);

        directorio.insertar("A1", "Ana Torres");
        directorio.insertar("B0", "Bruno Diaz");
        directorio.insertar("C1", "Carla Vera");

        directorio.mostrarTabla();
        System.out.println("Buscar A1: " + directorio.buscar("A1"));
        System.out.println("Buscar B0: " + directorio.buscar("B0"));

        // TODO 5: Insertar "D0" (colisiona con "C1") y "E2" (colisiona con "A1" y
        // "B0"),
        // actualizar el valor de "A1", eliminar "B0" y mostrar la tabla final con su
        // factor de carga.

    }
}
