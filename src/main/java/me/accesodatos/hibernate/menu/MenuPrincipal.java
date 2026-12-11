package me.accesodatos.hibernate.menu;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import me.accesodatos.hibernate.controlador.Controlador;
import me.accesodatos.hibernate.matriculacion.SimulacionMatriculacion;
import me.accesodatos.hibernate.vista.ListadoMatriculados;

// ----------Bucle del menú: lee la opción y llama a la clase que toca------------
public class MenuPrincipal {

    private static final int OPCION_SALIR = 0;
    private static final Path DATOS_ALUMNOS = Paths.get("datos", "alumnos.csv");
    private static final Path DATOS_MODULOS = Paths.get("datos", "modulos.csv");

    private final String nombrePU;
    private final String[] args;
    private final Controlador controlador;

    public MenuPrincipal(String nombrePU, String[] args) {
        this.nombrePU = nombrePU;
        this.args = args;
        this.controlador = Controlador.getInstanciaControlador(nombrePU);
    }

    public void iniciar() {
        Scanner input = new Scanner(System.in);
        int opcion;

        do {
            VistaMenu.mostrar();

            // ----------Si no es un número, se vuelve a pedir------------
            while (!input.hasNextInt()) {
                System.out.print("Por favor, introduce un número: ");
                input.next();
            }
            opcion = input.nextInt();

            ejecutarOpcion(opcion);

        } while (opcion != OPCION_SALIR);
    }

    private void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                Path ruta = (args.length > 0) ? Paths.get(args[0]) : DATOS_ALUMNOS;
                System.out.printf("Ingestando fichero %s%n", ruta);
                controlador.ingestarDatosAlumnos(ruta.toString());
                break;
            case 2:
                controlador.borrarDatos(false, "alumnos");
                break;
            case 3:
                controlador.borrarDatos(true, "alumnos");
                break;
            case 10:
                System.out.printf("Ingestando fichero %s%n", DATOS_MODULOS);
                controlador.ingesterDatosModulos(DATOS_MODULOS.toString());
                break;
            case 13:
                controlador.borrarDatos(true, "modulos");
                break;
            case 20:
                SimulacionMatriculacion.simulacionMatriculacion(nombrePU);
                break;
            case 21:
                ListadoMatriculados.mostrar(nombrePU);
                break;
            case 23:
                controlador.borrarDatos(true, "matriculas");
                break;
            case OPCION_SALIR:
                System.out.println("Cerrando el programa");
                break;
            default:
                System.out.println("Opción no disponible");
        }
    }
}
