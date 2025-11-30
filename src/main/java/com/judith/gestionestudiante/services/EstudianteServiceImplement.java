package com.judith.gestionestudiante.services;
/*
 * Autor: Judith Piedra
 * Fecha: 30/11/2025
 * Descripción: Esta clase denominada EstudianteServiceImplement,
 * contiene la implementación delos métodos que se utilizarán para
 * comunicarse con el cliente
 */
import com.judith.gestionestudiante.modelos.Estudiantes;
import com.judith.gestionestudiante.modelos.Notas;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

// Se genera automaticamente el WLS para conectarnos
@WebService(endpointInterface = "com.judith.gestionestudiante.services.EstudianteService")
// Se implementa la clase, inicializando 3 parámetros para guardar la información
public class EstudianteServiceImplement implements EstudianteService {
    private static final List<Estudiantes> estudiantes = new ArrayList<>();
    private static final List<Notas> notasList = new ArrayList<>();
    private static final AtomicLong idGenerado = new AtomicLong();

    // Para saber que estos métodos van a ser utilizados desde otra aplicación que no está dentro de nuestro proyecto
    @WebMethod
    @Override
    public List<Estudiantes> listar() {
        return estudiantes; // retorna lo que creamos desde el cliente
    }

    @WebMethod
    // Va a recibir un estudiante, se va a crear el estudiante, se setea el id estudiante en
    // funcion del idGenerado y después se añade el estudiante a la lista anterior
    @Override
    public Estudiantes estudiante(Estudiantes estudiantes) {
        estudiantes.setIdEstudiante(idGenerado.getAndIncrement());
        EstudianteServiceImplement.estudiantes.add(estudiantes);
        return estudiantes;
    }

    @WebMethod
    // se calculan las notas
    @Override
    public Notas calcularNotas(Long idEstudiante, double n1,
                               double n2, double n3, double examen) {
        Estudiantes estudiantes = EstudianteServiceImplement.estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante)) // filtra el idEstudienta
                .findFirst() // muestra las notas del estudiante
                .orElse(null);
        if(estudiantes == null){
            return null;
        }
        double promedio = n1 * 0.22 + n2 * 0.22 + n3 * 0.22 + examen * 0.34;
        String estado;
        if(promedio>= 7.0 && promedio<= 10.0) {
            estado = "Aprobado";
        } else if (promedio>3.6 && promedio<= 6.99) {
            estado = "Supletorio";
        } else {
            estado = "Reprobado";
        }
        // Se crea el objeto notas, y se setea todos los parámetros
        Notas notas = new Notas();
        notas.setIdEstudiante(idEstudiante);
        notas.setNota1(n1);
        notas.setNota2(n2);
        notas.setNota3(n3);
        notas.setExamen(examen);
        notas.setPromedio(promedio);
        notas.setEstado(estado);

        notasList.add(notas); // se añade todos los datos
        return notas; // retorna las notas
    }

    @WebMethod
    // Para la búsqueda por id
    @Override
    public Estudiantes buscarPorId(Long id) { // recibe el id
        return estudiantes.stream() // busca 1 por 1
                .filter(e -> e.getIdEstudiante().equals(id))// se filtra
                .findFirst() // se encuentra el dato
                .orElse(null); // o retorna nulo
    }

    @WebMethod
    // Para obtener notas por id de estudiante
    @Override
    public Notas obtenerNotas(Long idEstudiante) { // recibe el id
        return notasList.stream() // busca 1 por 1
                .filter( n-> n.getIdEstudiante().equals(idEstudiante)) // se filtra
                .findFirst()// se encuentra el dato
                .orElse(null);// o retorna nulo
    }
}