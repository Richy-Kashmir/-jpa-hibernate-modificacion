package me.accesodatos.hibernate.vista;

import java.util.List;
import me.accesodatos.hibernate.consultas.ConsultasMatricula;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Matricula;
import me.accesodatos.hibernate.modelo.Modulo;

// ----------Muestra por consola la tabla de alumnos matriculados------------
public class ListadoMatriculados {

    private static final String FORMATO = "| %-3s | %-6s | %-22s | %-30s | %-6s | %-40s | %5s |%n";
    private static final String LINEA = "+-----+--------+------------------------+--------------------------------"
            + "+--------+------------------------------------------+-------+";

    public static void mostrar(String nombrePU) {
        ConsultasMatricula consultas = new ConsultasMatricula(nombrePU);
        List<Matricula> matriculas = consultas.listarMatriculas();

        System.out.println();
        System.out.println("=== LISTADO DE ALUMNOS MATRICULADOS ===");

        // ----------Si la tabla está vacía avisamos y salimos------------
        if (matriculas.isEmpty()) {
            System.out.println("No hay alumnos matriculados todavía (usa la opción 20).");
            return;
        }

        pintarCabecera();

        int numero = 1;
        for (Matricula m : matriculas) {
            pintarFila(numero, m);
            numero++;
        }

        System.out.println(LINEA);
        System.out.printf("Total de matrículas: %d%n", matriculas.size());
    }

    private static void pintarCabecera() {
        System.out.println(LINEA);
        System.out.printf(FORMATO, "Nº", "ID Mat", "Alumno", "Correo", "Código", "Módulo", "Horas");
        System.out.println(LINEA);
    }

    private static void pintarFila(int numero, Matricula m) {
        Alumno a = m.getAlumno();
        Modulo mo = m.getModuloFP();
        String nombreCompleto = a.getNombre() + " " + a.getApellidos();

        System.out.printf(FORMATO,
                numero,
                m.getMatriculaId(),
                recortar(nombreCompleto, 22),
                recortar(a.getCorreoElectronico(), 30),
                mo.getCodModulo(),
                recortar(mo.getNombreModulo(), 40),
                mo.getHorasModulo());
    }

    // ----------Corta textos largos para que no se descuadre la tabla------------
    private static String recortar(String texto, int maximo) {
        if (texto.length() <= maximo) {
            return texto;
        }
        return texto.substring(0, maximo - 3) + "...";
    }
}
