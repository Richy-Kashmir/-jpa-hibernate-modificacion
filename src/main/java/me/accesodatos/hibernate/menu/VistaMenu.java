package me.accesodatos.hibernate.menu;

// ----------Se encarga solo de pintar el menú por consola------------
public class VistaMenu {

    public static void mostrar() {
        System.out.println();
        System.out.println("=== Gestión de Alumnos ===");
        System.out.println("1. Ingesta los datos de Alumnos");
        System.out.println("2. Borrar datos de Alumnos");
        System.out.println("3. Borrar la tabla Alumnos");
        System.out.println("=== Gestión de Modulos ===");
        System.out.println("10. Ingesta de los datos de Modulos");
        System.out.println("13. Borrar la tabla Modulos");
        System.out.println("=== Matriculación ===");
        System.out.println("20. Simulación de Matriculación (Se ha agregado los 5 matriculas pedidas)");
        System.out.println("21. Listar alumnos matriculados");
        System.out.println("23. Borrar la tabla Matriculas");
        System.out.println("0. Salir");
        System.out.print("Elije una opción: ");
    }
}
