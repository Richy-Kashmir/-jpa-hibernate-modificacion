package me.accesodatos.hibernate.consultas;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;
import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Matricula;
import me.accesodatos.hibernate.modelo.Modulo;

// ----------Consultas JPQL sobre matrículas, alumnos y módulos------------
public class ConsultasMatricula {

    private final String nombrePU;

    public ConsultasMatricula(String nombrePU) {
        this.nombrePU = nombrePU;
    }

    // ----------Todas las matrículas con su alumno y módulo, ordenadas------------
    public List<Matricula> listarMatriculas() {
        String jpql = "SELECT m FROM Matricula m "
                + "JOIN FETCH m.alumno a "
                + "JOIN FETCH m.moduloFP mo "
                + "ORDER BY a.apellidos, a.nombre, mo.codModulo";

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU);
                EntityManager em = emf.createEntityManager()) {

            return em.createQuery(jpql, Matricula.class).getResultList();

        } catch (Exception e) {
            System.err.println("Error al listar las matrículas");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // ----------Número de registros que hay en la tabla matriculas------------
    public long contarMatriculas() {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU);
                EntityManager em = emf.createEntityManager()) {

            return em.createQuery("SELECT COUNT(m) FROM Matricula m", Long.class)
                    .getSingleResult();

        } catch (Exception e) {
            System.err.println("Error al contar las matrículas");
            e.printStackTrace();
            return -1;
        }
    }

    // ----------Todos los alumnos de la tabla alumnos------------
    public List<Alumno> listarAlumnos() {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU);
                EntityManager em = emf.createEntityManager()) {

            return em.createQuery("SELECT a FROM Alumno a ORDER BY a.idAlumno", Alumno.class)
                    .getResultList();

        } catch (Exception e) {
            System.err.println("Error al listar los alumnos");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // ----------Módulos que todavía no tienen ninguna matrícula------------
    // ----------(la relación @OneToOne no deja repetir módulo)------------
    public List<Modulo> listarModulosLibres() {
        String jpql = "SELECT mo FROM Modulo mo "
                + "WHERE mo.codModulo NOT IN "
                + "(SELECT ma.moduloFP.codModulo FROM Matricula ma) "
                + "ORDER BY mo.codModulo";

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(nombrePU);
                EntityManager em = emf.createEntityManager()) {

            return em.createQuery(jpql, Modulo.class).getResultList();

        } catch (Exception e) {
            System.err.println("Error al buscar los módulos libres");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
