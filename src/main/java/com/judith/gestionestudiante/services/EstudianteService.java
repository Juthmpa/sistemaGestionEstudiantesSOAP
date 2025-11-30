package com.judith.gestionestudiante.services;
/*
 * Autor: Judith Piedra
 * Fecha: 30/11/2025
 * Descripción: Esta clase denominada EstudianteService,
 * contiene los métodos que se utilizarán para comunicarse con el cliente
 */

import com.judith.gestionestudiante.modelos.Estudiantes;
import com.judith.gestionestudiante.modelos.Notas;
import jakarta.jws.WebService;

import java.util.List;

// Notación para WebService para que se cree este servicio
@WebService
public interface EstudianteService {
    // Listar estudiantes
    List<Estudiantes> listar();
    // Objeto que recibe parámetros
    Estudiantes estudiante (Estudiantes estudiantes);
    // Método para calcular notas de tipo notas
    Notas calcularNotas(Long idEstudiante, double n1,
                        double n2, double n3, double examen);
    // Método para buscar por id al estudiante recibe el parámetro id
    Estudiantes buscarPorId(Long id);
    // Método para obtener notas y recibe el parámetro idEstudiantes para traer las notas de este estudiante
    Notas obtenerNotas(Long idEstudiante);
}
