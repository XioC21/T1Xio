package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.entity.*;
import org.example.service.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionUP");
        EntityManager em = emf.createEntityManager();

        ProfesorService profesorService = new ProfesorService(em);
        CursoService cursoService = new CursoService(em);
        EstudianteService estudianteService = new EstudianteService(em);
        InscripcionService inscripcionService = new InscripcionService(em);

        Profesor p1 = new Profesor(); p1.setNombre("David Peña"); p1.setEspecialidad("Algoritmos y Estructura");
        Profesor p2 = new Profesor(); p2.setNombre("Luis Vargas"); p2.setEspecialidad("Análisis y Diseño de Datos");
        profesorService.registrar(p1);
        profesorService.registrar(p2);

        Curso c1 = new Curso(); c1.setNombre("Programación Orientada a Objetos"); c1.setCodigo("POO101"); c1.setCreditos(4);
        Curso c2 = new Curso(); c2.setNombre("Gestión TI"); c2.setCodigo("GTI102"); c2.setCreditos(2);
        cursoService.registrar(c1);
        cursoService.registrar(c2);

        c1.setProfesores(List.of(p1));
        c2.setProfesores(List.of(p2));

        cursoService.registrar(c1);
        cursoService.registrar(c2);

        Estudiante e1 = new Estudiante(); e1.setNombre("Jaime Chomba"); e1.setEmail("jaime@mail.com"); e1.setMatricula("20250730");
        Estudiante e2 = new Estudiante(); e2.setNombre("Victor Hernandez"); e2.setEmail("victor@mail.com"); e2.setMatricula("20250731");
        Estudiante e3 = new Estudiante(); e3.setNombre("Jhadyra Arnao"); e3.setEmail("jhadyra@mail.com"); e3.setMatricula("20250732");
        estudianteService.registrar(e1);
        estudianteService.registrar(e2);
        estudianteService.registrar(e3);

        Inscripcion i1 = new Inscripcion(); i1.setCurso(c1); i1.setEstudiante(e1);
        i1.setFechaInscripcion(LocalDate.of(2025, 7, 25)); i1.setEstado(EstadoInscripcion.CONFIRMADA);

        Inscripcion i2 = new Inscripcion(); i2.setCurso(c2); i2.setEstudiante(e2);
        i2.setFechaInscripcion(LocalDate.of(2025, 7, 26)); i2.setEstado(EstadoInscripcion.CONFIRMADA);

        Inscripcion i3 = new Inscripcion(); i3.setCurso(c1); i3.setEstudiante(e3);
        i3.setFechaInscripcion(LocalDate.of(2025, 7, 27)); i3.setEstado(EstadoInscripcion.CONFIRMADA);

        Inscripcion i4 = new Inscripcion(); i4.setCurso(c2); i4.setEstudiante(e1);
        i4.setFechaInscripcion(LocalDate.of(2025, 7, 28)); i4.setEstado(EstadoInscripcion.PENDIENTE);


        inscripcionService.registrar(i1);
        inscripcionService.registrar(i2);
        inscripcionService.registrar(i3);
        inscripcionService.registrar(i4);

        System.out.println("Datos insertados");

        em.close();
        emf.close();
    }
}