package me.accesodatos.hibernate.matriculacion;

import java.util.Collections;
import java.util.List;
import me.accesodatos.hibernate.consultas.ConsultasMatricula;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

// ----------Simula matrículas hasta llegar a un máximo de 5 en la tabla------------
public class SimulacionMatriculacion {

    private static final int MAX_MATRICULAS = 5;

    public static void simulacionMatriculacion(String nombre_pu) {
        ConsultasMatricula consultas = new ConsultasMatricula(nombre_pu);
        MatriculacionServicio servicio = new MatriculacionServicio(nombre_pu);

        // ----------Miramos cuántas matrículas hay ya------------
        long existentes = consultas.contarMatriculas();
        if (existentes < 0) {
            return;
        }
        long huecos = MAX_MATRICULAS - existentes;

        System.out.printf("%n--- Simulación de matriculación ---%n");
        System.out.printf("Matrículas actuales: %d de %d%n", existentes, MAX_MATRICULAS);

        if (huecos <= 0) {
            System.out.println("Ya se ha alcanzado el máximo de matrículas. No se crea ninguna.");
            return;
        }

        // ----------Cargamos alumnos y módulos sin matrícula------------
        List<Alumno> alumnos = consultas.listarAlumnos();
        List<Modulo> modulosLibres = consultas.listarModulosLibres();

        if (alumnos.isEmpty() || modulosLibres.isEmpty()) {
            System.out.println("Faltan datos: ingesta alumnos (opción 1) y módulos (opción 10).");
            return;
        }

        // ----------Mezclamos para que cada simulación sea distinta------------
        Collections.shuffle(alumnos);
        Collections.shuffle(modulosLibres);

        int aCrear = (int) Math.min(huecos, modulosLibres.size());
        System.out.printf("Se van a crear %d matrícula(s)%n%n", aCrear);

        // ----------Un módulo distinto por matrícula y alumnos repartidos------------
        for (int i = 0; i < aCrear; i++) {
            Alumno alumno = alumnos.get(i % alumnos.size());
            Modulo modulo = modulosLibres.get(i);

            servicio.matriculacion(modulo, alumno);
            System.out.printf("  %d) %s %s  ->  %s%n", i + 1,
                    alumno.getNombre(), alumno.getApellidos(), modulo);
        }

        System.out.printf("%nSimulación terminada. Usa la opción 21 para ver el listado.%n");
    }
}
